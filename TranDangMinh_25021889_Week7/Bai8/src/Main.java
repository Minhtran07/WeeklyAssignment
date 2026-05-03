import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    // Kiểm tra số nguyên tố
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] arrays = new int[n][];

        for (int i = 0; i < n; i++) {
            int m = sc.nextInt();
            arrays[i] = new int[m];
            for (int j = 0; j < m; j++) {
                arrays[i][j] = sc.nextInt();
            }
        }

        // Hai thread pool riêng biệt cho Giai đoạn 1 và Giai đoạn 2
        ExecutorService pool1 = Executors.newFixedThreadPool(n);
        ExecutorService pool2 = Executors.newFixedThreadPool(n);

        // Tổng kết quả cuối cùng (thread-safe)
        AtomicLong totalSum = new AtomicLong(0);

        // Dùng BlockingQueue để chuyển kết quả từ Giai đoạn 1 sang Giai đoạn 2
        // mà không cần pool2 được gọi bên trong task của pool1
        BlockingQueue<int[]> stage1Results = new LinkedBlockingQueue<>();

        // Submit Giai đoạn 2 lên pool2 (chạy độc lập, lắng nghe queue)
        List<Future<Long>> stage2Futures = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            final int arrayIndex = i;
            Callable<Long> stage2Task = () -> {
                // Lấy kết quả Giai đoạn 1 từ queue (block nếu chưa có)
                int[] primes = stage1Results.take();
                long value = 0;
                if (primes.length % 2 == 0) {
                    // Số lượng số nguyên tố chẵn → tính tổng bình phương
                    for (int p : primes) value += (long) p * p;
                    System.out.println("Stage 2 - Array " + arrayIndex + ": sum of squares = " + value);
                } else {
                    // Số lượng số nguyên tố lẻ → tính tổng lập phương
                    for (int p : primes) value += (long) p * p * p;
                    System.out.println("Stage 2 - Array " + arrayIndex + ": sum of cubes = " + value);
                }
                totalSum.addAndGet(value);
                return value;
            };
            stage2Futures.add(pool2.submit(stage2Task));
        }

        // Submit Giai đoạn 1 lên pool1 — xong thì đẩy kết quả vào queue
        List<Future<?>> stage1Futures = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            final int[] arr = arrays[i];
            final int idx = i;
            Callable<Void> stage1Task = () -> {
                List<Integer> primeList = new ArrayList<>();
                for (int num : arr) {
                    if (isPrime(num)) primeList.add(num);
                }
                // In kết quả Giai đoạn 1 ngay khi xong
                System.out.println("Stage 1 - Array " + idx + ": " + primeList);

                // Đẩy kết quả vào queue để Giai đoạn 2 lấy
                int[] primesArr = primeList.stream().mapToInt(Integer::intValue).toArray();
                stage1Results.put(primesArr);
                return null;
            };
            stage1Futures.add(pool1.submit(stage1Task));
        }

        // Chờ tất cả Giai đoạn 2 hoàn thành
        for (Future<Long> f : stage2Futures) {
            try { f.get(); } catch (Exception e) { /* bỏ qua */ }
        }

        pool1.shutdown();
        pool2.shutdown();

        System.out.println("Total = " + totalSum.get());
        sc.close();
    }
}
