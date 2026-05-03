class Transaction {
    private final String transactionId;
    private final double amount;
    private final String timestamp;
    public Transaction(String transactionId, double amount, String timestamp) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.timestamp = timestamp;
    }
    public String getTransactionId() { return transactionId; }
    public double getAmount() { return amount; }
    public String getTimestamp() { return timestamp; }
    @Override
    public String toString() {
        return "[" + transactionId + " | " + amount + "$ | " + timestamp + "]";
    }
}
class Account {
    private String accountId;
    private double balance;
    private Transaction[] history;
    private int count = 0;
    public Account(String accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
        this.history = new Transaction[5];
    }
    public void addTransaction(Transaction t) {
        if (count < history.length) {
            history[count++] = t;
            this.balance += t.getAmount();
        }
    }
    public Transaction[] getHistory() {
        Transaction[] copy = new Transaction[count];
        for (int i = 0; i < count; i++) {
            copy[i] = history[i];
        }
        return copy;
    }
}
public class Main {
    public static void main(String[] args) {
        Account myAcc = new Account("VUA-001", 0);
        myAcc.addTransaction(new Transaction("T1", 100, "08:00"));
        myAcc.addTransaction(new Transaction("T2", 200, "09:00"));
        Transaction[] list = myAcc.getHistory();
        list[0] = null;
        System.out.println("Giao dich 1 van con: " + myAcc.getHistory()[0].getAmount() + "$");
    }
}