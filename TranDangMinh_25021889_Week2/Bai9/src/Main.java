import java.util.Scanner;
class Product {
    private String name;
    private double price;
    private int quantity;
    private double discount;
    private static double taxRate = 0.1;
    private static double totalRevenue = 0;
    public Product(String name, double price, int quantity, double discount) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.discount = discount;
    }
    public static void updateTaxRate(double newRate) {
        taxRate = newRate;
    }
    public double calculateFinalPrice() {
        return (price - discount) * (1 + taxRate);
    }
    public void updateDiscount(double newDiscount) {
        this.discount = newDiscount;
    }
    public void sell(int amount) {
        if (amount <= quantity) {
            this.quantity -= amount;
            double earned = amount * calculateFinalPrice();
            totalRevenue += earned;
            System.out.println("Ban thanh cong " + amount + " " + name);
        } else {
            System.err.println("Loi: Khong du hang trong kho cho " + name);
        }
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product p1 = new Product(sc.next(), sc.nextDouble(), sc.nextInt(), sc.nextDouble());
        Product p2 = new Product(sc.next(), sc.nextDouble(), sc.nextInt(), sc.nextDouble());
        p1.sell(sc.nextInt());
        p2.sell(sc.nextInt());
        System.out.println("p1: " + p1.calculateFinalPrice());
        System.out.println("p2: " + p2.calculateFinalPrice());
        Product.updateTaxRate(0.08);
        System.out.println("p1: " + p1.calculateFinalPrice());
        System.out.println("p2: " + p2.calculateFinalPrice());
        p1.updateDiscount(10.0);
        System.out.println("p1: " + p1.calculateFinalPrice() + " (Thay doi)");
        System.out.println("p2: " + p2.calculateFinalPrice() + " (Khong doi)");
        System.out.println(Product.getTotalRevenue());
    }
}