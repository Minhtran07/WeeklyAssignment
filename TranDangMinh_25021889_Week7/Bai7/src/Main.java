import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;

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

        // n mảng được xử lý đồng thời trong các luồng riêng biệt chạy song song
        ExecutorService executor = Executors.newFixedThreadPool(n);
        List<Future<Integer>> futures = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            final int[] arr = arrays[i];
            Callable<Integer> task = () -> {
                int count = 0;
                for (int num : arr) {
                    if (isPrime(num)) count++;
                }
                return count;
            };
            futures.add(executor.submit(task));
        }

        // Tổng hợp đủ kết quả của tất cả các luồng trước khi in kết luận
        int[] counts = new int[n];
        for (int i = 0; i < n; i++) {
            try {
                counts[i] = futures.get(i).get();
            } catch (ExecutionException e) {
                counts[i] = 0;
            }
        }

        executor.shutdown();

        // In kết quả từng mảng
        for (int i = 0; i < n; i++) {
            System.out.println("Array " + i + ": " + counts[i]);
        }

        // Tìm mảng có nhiều số nguyên tố nhất (có thể nhiều mảng cùng đứng đầu)
        int maxCount = 0;
        for (int c : counts) {
            if (c > maxCount) maxCount = c;
        }

        List<Integer> winners = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (counts[i] == maxCount) winners.add(i);
        }

        if (maxCount == 0) {
            System.out.println("Most primes: None");
        } else if (winners.size() == 1) {
            System.out.println("Most primes: Array " + winners.get(0) + " with " + maxCount + " primes");
        } else {
            StringBuilder sb = new StringBuilder("Most primes: ");
            for (int i = 0; i < winners.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append("Array ").append(winners.get(i));
            }
            sb.append(" with ").append(maxCount).append(" primes");
            System.out.println(sb);
        }

        sc.close();
    }
}
