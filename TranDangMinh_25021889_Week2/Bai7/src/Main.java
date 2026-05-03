class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return name + " - Gia: " + price + "$";
    }
}

class Inventory {
    private Product[] items;

    public Inventory(Product[] initialItems) {
        this.items = new Product[initialItems.length];
        for (int i = 0; i < initialItems.length; i++) {
            this.items[i] = initialItems[i];
        }
    }
    public void showItems() {
        for (Product x : items) {
            System.out.println(x);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P01", "Laptop", 1000.0);
        Product p2 = new Product("P02", "Mouse", 20.0);
        Product[] arr = {p1, p2};

        Inventory kho = new Inventory(arr);

        System.out.println("--- Dang thay doi gia ben ngoai... ---");
        arr[0].setPrice(5000.0);

        System.out.println("Danh sach san pham trong kho:");
        kho.showItems();
    }
}
