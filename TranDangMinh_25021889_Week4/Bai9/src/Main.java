import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
abstract class Product{
    protected String id;
    protected String name;
    public Product(String id, String name){
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    abstract public String getInfo();
}
class FoodProduct extends Product{
    private String expireDate;
    public FoodProduct (String id, String name, String expireDate){
        super(id, name);
        this.expireDate = expireDate;
    }

    @Override
    public String getInfo() {
        return name + " - " + expireDate;
    }
}
class ElectronicProduct extends Product{
    private int warrantyMonths;
    public ElectronicProduct (String id, String name, int warrantyMonths){
        super(id,name);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getInfo() {
        return name + " - " + warrantyMonths + " tháng bảo hành";
    }
}
class WareHouse<T extends Product>{
    private List<T> productList;
    public WareHouse(){
        this.productList = new ArrayList<>();
    }
    public void addProduct(T product){
        productList.add(product);
    }
    public void removeProduct(T product){
        productList.remove(product);
    }
    public void checkInventory(){
        for (T product : productList){
            System.out.println(product.getInfo());
        }
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        WareHouse<FoodProduct> foodProductWareHouse = new WareHouse<>();
        WareHouse<ElectronicProduct> electronicProductWareHouse = new WareHouse<>();
        for (int i = 0; i<n; i ++){
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            String type = parts[0];
            String id = parts[1];
            String name = parts[2];
            if (type.equals("F")){
                String expireDate = parts[3];
                foodProductWareHouse.addProduct(new FoodProduct(id,name,expireDate));
            } else if (type.equals("E")) {
                int warrantyMonths = Integer.parseInt(parts[3]);
                electronicProductWareHouse.addProduct(new ElectronicProduct(id, name, warrantyMonths));
            }
        }
        System.out.println("Kho Thực phẩm:");
        foodProductWareHouse.checkInventory();
        System.out.println("Kho Điện tử:");
        electronicProductWareHouse.checkInventory();
        sc.close();
    }
}
