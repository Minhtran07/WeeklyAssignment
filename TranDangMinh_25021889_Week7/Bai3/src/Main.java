class BankAccount {
    private int balance = 0;

    // Phương thức gửi tiền đồng bộ hóa
    public synchronized void deposit(int amount) {
        balance += amount;
    }

    // Phương thức rút tiền đồng bộ hóa
    public synchronized void withdraw(int amount) {
        balance -= amount;
    }

    // Phương thức lấy số dư hiện tại
    public int getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        // Khởi tạo tài khoản với số dư ban đầu là 0
        BankAccount account = new BankAccount();

        // Luồng A: Gửi 100 vào tài khoản 1000 lần
        Thread threadA = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(100);
            }
        });

        // Luồng B: Rút 100 khỏi tài khoản 1000 lần
        Thread threadB = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.withdraw(100);
            }
        });

        // Bắt đầu chạy cả 2 luồng
        threadA.start();
        threadB.start();

        try {
            // Dùng join() để thread main chờ threadA và threadB chạy xong
            threadA.join();
            threadB.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // In ra số dư cuối cùng
        // Kỳ vọng: 0 (vì gửi 1000*100 và rút 1000*100)
        System.out.println("Final balance: " + account.getBalance());
    }
}