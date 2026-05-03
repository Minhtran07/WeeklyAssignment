public class BankAccount {
    private String accountNumber;
    private double balance;
    private String ownerName;
    public BankAccount( String accountNumber, String ownerName){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0;
    }
    public BankAccount(String accountNumber, String ownerName, double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (balance < 0){
            System.out.println("So du phai lon hon 0");
            this.balance = 0;
        }
        else this.balance = balance;

    }
    public void deposit(double amount){
        if (amount <= 0){
            System.out.println("So tien nap vao phai lon hon 0");
            return;
        }
        this.balance += amount;
        System.out.println("nap thanh cong" + amount);
    }
    public boolean withdraw(double amount){
        if (amount <= 0){
            System.out.println("So tien rut ra phai lon hon 0");
            return false;
        }
        if (amount > this.balance){
            System.out.println("So tien rut ra khong duoc lon hon so du");
            return false;
        }
        this.balance -= amount;

        System.out.println("thanh cong rut" + amount );
        return true;
    }
    public double getBalance(){
        return this.balance;
    }
    public static void main(String[] args){
        BankAccount myAcc = new BankAccount("MinhTran666", "DangMinh");
        System.out.println("Chu tai khoan: " + myAcc.accountNumber);
        System.out.println("Ten chu tai khoan: " + myAcc.ownerName);
        myAcc.deposit(90000);
        myAcc.withdraw(5000);
        System.out.println("So du hien tai la: " + myAcc.getBalance());    }
}
