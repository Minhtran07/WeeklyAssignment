import java.util.Scanner;
import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
class Product{
    protected String name;
    protected double basePrice;
    public Product(String name, double basePrice){
        this.name = name;
        this.basePrice = basePrice;
    }
    public String getName() {
        return name;
    }
    public double getFinalPrice() {
        return basePrice;
    }
}
class Electronics extends Product{
    private double warrantyCost;
    public Electronics(String name, double basePrice, double warrantyCost){
        super(name, basePrice);
        this.warrantyCost = warrantyCost;
    }

    @Override
    public double getFinalPrice() {
        return basePrice*1.1 + warrantyCost;
    }
    @Override
    public String toString(){
        return name + " - Electronics - " + getFinalPrice();
    }
}
class Food extends Product{
    private LocalDate HSD;
    private LocalDate CurrentDate;
    public Food(String name, double basePrice, LocalDate HSD, LocalDate CurrentDate){
        super(name, basePrice);
        this.HSD = HSD;
        this.CurrentDate = CurrentDate;
    }
    @Override
    public double getFinalPrice() {
        long nets = ChronoUnit.DAYS.between(CurrentDate, HSD);
        if (nets < 7){
            return basePrice * 0.8;
        }
        return basePrice;
    }
    @Override
    public String toString(){
        return name + " - Food - " + getFinalPrice();
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Product[] products = new Product[n];
        LocalDate currentDate = LocalDate.of(2026,3,16);
        for (int i = 0; i < n; i++){
            String line = sc.nextLine().trim();
            int first = line.indexOf('"');
            int last = line.lastIndexOf('"');
            char type = line.charAt(0);
            String name = line.substring(first + 1, last);
            String[] parterns = line.substring(last + 1).trim().split(" ");
            double basePrice = Double.parseDouble(parterns[0]);
            if (type == 'E'){
                double warrantyCost = Double.parseDouble(parterns[1]);
                products[i] = new Electronics(name, basePrice, warrantyCost);
            } else if (type == 'F') {
                LocalDate HSD = LocalDate.parse(parterns[1]);
                products[i] = new Food(name, basePrice, HSD, currentDate);
            }
        }
        double total = 0;
        for (Product x: products){
            if (x != null){
                System.out.println(x.toString());
                total += x.getFinalPrice();
            }
        }
        System.out.println("Total = " + total);
        sc.close();

    }
}
