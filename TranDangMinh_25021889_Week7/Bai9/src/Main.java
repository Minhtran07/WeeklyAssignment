import java.util.concurrent.locks.ReentrantLock;

// Lớp Counter được bảo vệ bởi ReentrantLock
class Counter {
    private int value = 0;
    private final ReentrantLock lock = new ReentrantLock();

    // Phương thức tăng counter an toàn với ReentrantLock
    public void increment() {
        lock.lock();
        try {
            value++;
        } finally {
            lock.unlock();
        }
    }

    // Phương thức tăng counter dùng tryLock() để tránh chờ vô hạn
    public void tryIncrement() {
        if (lock.tryLock()) {
            try {
                value++;
            } finally {
                lock.unlock();
            }
        } else {
            // Không lấy được lock → bỏ qua lần tăng này
            System.out.println(Thread.currentThread().getName() + ": Không lấy được lock, bỏ qua lần tăng này.");
        }
    }

    public int getValue() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        // Tạo 4 luồng, mỗi luồng tăng counter 10000 lần bằng increment()
        Thread[] threads = new Thread[4];
        for (int i = 0; i < 4; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) {
                    counter.increment();
                }
            }, "Thread-" + (i + 1));
        }

        // Khởi chạy tất cả 4 luồng
        for (Thread t : threads) t.start();

        // Dùng join() để đợi tất cả hoàn thành
        for (Thread t : threads) t.join();

        // Kết quả kỳ vọng: 40000
        System.out.println("Final counter value (increment): " + counter.getValue());

        // --- Demo tryLock() ---
        Counter counter2 = new Counter();
        Thread[] tryThreads = new Thread[4];
        for (int i = 0; i < 4; i++) {
            tryThreads[i] = new Thread(() -> {
                for (int j = 0; j < 10; j++) {
                    counter2.tryIncrement();
                }
            }, "TryThread-" + (i + 1));
        }

        for (Thread t : tryThreads) t.start();
        for (Thread t : tryThreads) t.join();

        System.out.println("Final counter value (tryLock demo): " + counter2.getValue());
    }
}
