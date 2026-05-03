import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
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

        ExecutorService executor = Executors.newFixedThreadPool(n);
        List<Future<Integer>> futures = new ArrayList<>();

        // Mỗi mảng được xử lý bởi một Callable<Integer> riêng biệt
        for (int i = 0; i < n; i++) {
            SecondLargestTask task = new SecondLargestTask(arrays[i], i);
            futures.add(executor.submit(task));
        }

        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            try {
                Integer result = futures.get(i).get();
                if (result == null) {
                    // Mảng không có số lớn thứ hai hợp lệ: bỏ qua, không crash
                    System.out.println("Array " + i + ": Not found");
                } else {
                    System.out.println("Array " + i + ": second largest = " + result);
                    totalSum += result;
                }
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Array " + i + ": Error - " + e.getMessage());
            }
        }

        System.out.println("Sum = " + totalSum);

        executor.shutdown();
        sc.close();
    }
}
