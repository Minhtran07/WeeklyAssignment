import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class BookStore {
    // Lưu trữ số lượng sách (Tên sách -> Số lượng)
    private final Map<String, Integer> stock = new HashMap<>();

    // Khởi tạo ReentrantReadWriteLock
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    // Phương thức ĐỌC: Sử dụng readLock
    public int getStock(String title) {
        lock.readLock().lock(); // Chặn Write, cho phép nhiều Read cùng lúc
        try {
            System.out.println("[ĐỌC] " + Thread.currentThread().getName() + " đang kiểm tra sách: '" + title + "'...");
            Thread.sleep(500); // Giả lập thời gian đọc
            int currentStock = stock.getOrDefault(title, 0);
            System.out.println("[ĐỌC] " + Thread.currentThread().getName() + " hoàn tất. Số lượng '" + title + "': " + currentStock);
            return currentStock;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return 0;
        } finally {
            lock.readLock().unlock();
        }
    }

    // Phương thức GHI: Sử dụng writeLock
    public void addBook(String title, int qty) {
        lock.writeLock().lock(); // Chặn toàn bộ cả Read và Write khác
        try {
            System.out.println("[GHI] " + Thread.currentThread().getName() + " đang NHẬP " + qty + " cuốn '" + title + "'...");
            Thread.sleep(1000); // Giả lập thời gian nhập kho
            stock.put(title, stock.getOrDefault(title, 0) + qty);
            System.out.println("[GHI] " + Thread.currentThread().getName() + " nhập xong. Tổng '" + title + "': " + stock.get(title));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }

    // Phương thức GHI: Sử dụng writeLock
    public void borrow(String title, int qty) {
        lock.writeLock().lock(); // Chặn toàn bộ cả Read và Write khác
        try {
            System.out.println("[GHI] " + Thread.currentThread().getName() + " đang MƯỢN " + qty + " cuốn '" + title + "'...");
            Thread.sleep(1000); // Giả lập thời gian xử lý mượn
            int currentStock = stock.getOrDefault(title, 0);
            if (currentStock >= qty) {
                stock.put(title, currentStock - qty);
                System.out.println("[GHI] " + Thread.currentThread().getName() + " mượn THÀNH CÔNG. Còn lại '" + title + "': " + stock.get(title));
            } else {
                System.out.println("[GHI] " + Thread.currentThread().getName() + " mượn THẤT BẠI. Không đủ sách '" + title + "'.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }

    public static void main(String[] args) {
        BookStore store = new BookStore();

        // 1. Khởi tạo một vài sách có sẵn (Thực hiện trên Main thread)
        System.out.println("--- KHỞI TẠO DỮ LIỆU ---");
        store.addBook("Clean Code", 10);
        store.addBook("Design Patterns", 5);
        System.out.println("------------------------\n");

        // 2. Tạo 3 luồng ĐỌC (Kiểm tra số lượng sách)
        Runnable readTask1 = () -> store.getStock("Clean Code");
        Runnable readTask2 = () -> store.getStock("Design Patterns");
        Runnable readTask3 = () -> store.getStock("Clean Code");

        Thread reader1 = new Thread(readTask1, "Reader-1");
        Thread reader2 = new Thread(readTask2, "Reader-2");
        Thread reader3 = new Thread(readTask3, "Reader-3");

        // 3. Tạo 2 luồng GHI (Mượn và Nhập sách)
        Runnable writeTask1 = () -> store.borrow("Clean Code", 3);
        Runnable writeTask2 = () -> store.addBook("Design Patterns", 5);

        Thread writer1 = new Thread(writeTask1, "Writer-1");
        Thread writer2 = new Thread(writeTask2, "Writer-2");

        // 4. Chạy các luồng đồng thời
        // Khởi chạy các luồng đọc trước để thấy chúng có thể chạy song song
        reader1.start();
        reader2.start();
        reader3.start();

        // Delay một chút trước khi gọi Write để các luồng Read kịp vào khóa
        try { Thread.sleep(100); } catch (InterruptedException e) {}

        // Khởi chạy các luồng ghi
        writer1.start();
        writer2.start();
    }
}