import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử n: ");
        int n = sc.nextInt();
        int[] array = new int[n];
        System.out.println("Nhập " + n + " số nguyên:");
        for (int i = 0; i < n; i ++){
            array[i] = sc.nextInt();
        }
        int k = 4;
        ExecutorService executor = Executors.newFixedThreadPool(k);
        List<Future<Integer>> futures = new ArrayList<>();
        int chunkSize = (int) Math.ceil((double) n/k);
        for (int i = 0; i < k ; i++){
            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, n);
            if (start < n) {
                // Khởi tạo đối tượng từ class SumTask riêng biệt
                SumTask task = new SumTask(array, start, end);
                Future<Integer> future = executor.submit(task);
                futures.add(future);
            }
        }
        int totalSum = 0;
        try {
            // Lấy kết quả
            for (Future<Integer> future : futures) {
                totalSum += future.get();
            }

            System.out.println("-------------------------");
            System.out.println("Tổng cuối cùng của mảng là: " + totalSum);

        } catch (InterruptedException | ExecutionException e) {
            System.err.println("Đã xảy ra lỗi: " + e.getMessage());
        } finally {
            // Đóng ExecutorService
            executor.shutdown();
        }

        sc.close();
    }
}
