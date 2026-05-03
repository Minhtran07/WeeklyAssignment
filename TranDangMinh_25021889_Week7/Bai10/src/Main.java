// Tại sao cần volatile?
// Khi một biến KHÔNG có volatile, mỗi luồng có thể lưu bản sao của biến đó
// vào CPU cache riêng của mình. Luồng main gọi stop() và đặt running = false,
// nhưng luồng Worker có thể vẫn đọc bản sao cũ (running = true) từ cache của nó,
// dẫn đến vòng lặp while(running) chạy mãi không dừng.
//
// Từ khóa volatile buộc mọi luồng phải ĐỌC và GHI biến trực tiếp từ bộ nhớ chính
// (main memory), không qua cache. Nhờ vậy, khi main thread đặt running = false,
// Worker thread thấy giá trị mới ngay lập tức và thoát khỏi vòng lặp.

class Worker implements Runnable {
    // volatile đảm bảo thay đổi từ thread này được nhìn thấy ngay bởi thread khác
    private volatile boolean running = true;

    // Phương thức dừng luồng: đặt running = false
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            System.out.println("Working...");
            try {
                Thread.sleep(200); // In mỗi 200ms để không spam console
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        System.out.println("Worker stopped.");
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Worker worker = new Worker();
        Thread thread = new Thread(worker);

        // Bắt đầu chạy luồng
        thread.start();

        // Cho luồng chạy khoảng 1 giây
        Thread.sleep(1000);

        // Gọi stop() để dừng luồng
        System.out.println("Requesting stop...");
        worker.stop();

        // Đợi luồng kết thúc bằng join()
        thread.join();

        System.out.println("Main thread finished.");
    }
}
