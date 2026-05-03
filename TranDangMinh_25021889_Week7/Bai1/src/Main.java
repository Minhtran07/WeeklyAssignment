class Task implements Runnable{
    private String name;
    private long durationMs;
    public Task(String name, long durationMs){
        this.name = name;
        this.durationMs = durationMs;
    }

    @Override
    public void run() {
        System.out.println("Start " + name);
        try{
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
            System.out.println(name + " đã bị gián ");
        }
        System.out.println("End " + name);
    }
}
public class Main {
    public static void main(String[] args){
        Task task1 = new Task("Task A", 2000);
        Task task2 = new Task("Task B", 3000);
        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);
        // Bắt đầu cả 2 luồng (chạy song song)
        thread1.start();
        thread2.start();
        // Dùng join() để main thread đợi thread1 và thread2 hoàn thành
        try{
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Luồng chính (Main) đã bị gián đoạn");
        }
        System.out.println("All tasks done.");
    }
}
