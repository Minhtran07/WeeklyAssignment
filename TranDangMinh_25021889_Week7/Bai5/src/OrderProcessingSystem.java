import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

class Order {
    String id;
    long processMs;

    public Order(String id, long processMs) {
        this.id = id;
        this.processMs = processMs;
    }
}

public class OrderProcessingSystem {

    public static void main(String[] args) {
        // 1. Khởi tạo danh sách đơn hàng (Dữ liệu mẫu)
        List<Order> orders = new ArrayList<>();
        orders.add(new Order("ORD-001", 1200)); // Thành công
        orders.add(new Order("ORD-002", 2000)); // Thất bại (>1500ms)
        orders.add(new Order("ORD-003", 800));  // Thành công
        orders.add(new Order("ORD-004", 1600)); // Thất bại (>1500ms)
        orders.add(new Order("ORD-005", 1000)); // Thành công

        // 2. Dùng ExecutorService (fixed thread pool)
        int threadPoolSize = 3;
        ExecutorService executor = Executors.newFixedThreadPool(threadPoolSize);

        // 3. Chuẩn bị các biến dùng chung
        List<String> logs = new ArrayList<>();
        AtomicInteger successCount = new AtomicInteger(0);
        Object lock = new Object(); // Object dùng để đồng bộ hóa việc ghi log

        // Lưu trữ các Future để đợi kết quả
        List<Future<Boolean>> futures = new ArrayList<>();

        // 4. Tạo và submit các Callable
        for (Order order : orders) {
            Callable<Boolean> task = () -> {
                System.out.println("Start " + order.id);

                // Giả lập thời gian xử lý đơn hàng
                try {
                    Thread.sleep(order.processMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return false;
                }

                // Kiểm tra điều kiện thất bại
                boolean isSuccess = order.processMs <= 1500;

                if (isSuccess) {
                    // Dùng AtomicInteger để đếm số đơn thành công an toàn trong đa luồng
                    successCount.incrementAndGet();
                }

                // Đồng bộ hóa việc ghi vào list logs chung
                synchronized (lock) {
                    if (isSuccess) {
                        logs.add("DONE " + order.id);
                    } else {
                        logs.add("FAIL " + order.id);
                    }
                }

                return isSuccess;
            };

            futures.add(executor.submit(task));
        }

        // 5. Đợi tất cả các task hoàn thành bằng Future.get()
        for (Future<Boolean> future : futures) {
            try {
                // get() sẽ block cho đến khi task tương ứng hoàn thành
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Có lỗi trong quá trình xử lý: " + e.getMessage());
            }
        }

        // 6. Đóng ExecutorService đúng cách
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        // 7. In kết quả cuối cùng
        System.out.println("\n--- KẾT QUẢ ---");
        System.out.println("Success = " + successCount.get());
        System.out.println("Danh sách log theo thứ tự hoàn thành:");
        for (String log : logs) {
            System.out.println(log);
        }
    }
}
