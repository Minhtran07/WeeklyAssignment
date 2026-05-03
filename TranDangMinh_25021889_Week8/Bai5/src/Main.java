// ============================================================
// BÀI 5: THE DELIVERY CALCULATOR
// ============================================================
//
// Phân tích code gốc:
//   Nếu thêm loại đơn hàng mới, phải sửa ÍT NHẤT 2 chỗ trong class Order:
//     1. getDeliveryFee() – thêm else if mới
//     2. getLabel()       – thêm if mới
//   Vi phạm OCP (Open/Closed Principle): class không đóng với sửa đổi.
//   Dùng String "STANDARD"/"EXPRESS"/"FRAGILE" dễ sai chính tả, không có
//   compile-time check.
//
// Sau refactor (Replace Conditional with Polymorphism):
//   Thêm loại mới = thêm 1 class mới duy nhất, KHÔNG đụng code cũ.
// ============================================================

// ===== SAU REFACTOR =====
abstract class Order {
    protected final double weight;
    protected final double distance;

    public Order(double weight, double distance) {
        this.weight = weight;
        this.distance = distance;
    }

    public abstract double getDeliveryFee();
    public abstract String getLabel();

    @Override
    public String toString() {
        return getLabel() + " | weight=" + weight + "kg, dist=" + distance
                + "km | fee=" + getDeliveryFee() + " VND";
    }
}

class StandardOrder extends Order {
    public StandardOrder(double weight, double distance) { super(weight, distance); }

    @Override public double getDeliveryFee() { return weight * 3000 + distance * 500; }
    @Override public String getLabel()       { return "[THƯỜNG]"; }
}

class ExpressOrder extends Order {
    public ExpressOrder(double weight, double distance) { super(weight, distance); }

    @Override public double getDeliveryFee() { return (weight * 3000 + distance * 500) * 1.5; }
    @Override public String getLabel()       { return "[HỎA TỐC]"; }
}

class FragileOrder extends Order {
    public FragileOrder(double weight, double distance) { super(weight, distance); }

    @Override public double getDeliveryFee() { return weight * 5000 + distance * 700 + 20000; }
    @Override public String getLabel()       { return "[HÀNG DỄ VỠ]"; }
}

// Thêm loại mới: chỉ cần thêm 1 class – KHÔNG sửa bất kỳ class nào ở trên
class BulkyOrder extends Order {
    public BulkyOrder(double weight, double distance) { super(weight, distance); }

    @Override public double getDeliveryFee() { return weight * 4000 + distance * 600 + 50000; }
    @Override public String getLabel()       { return "[HÀNG CỒNG KỀNH]"; }
}

// ===== CODE GỐC (để đối chiếu output) =====
class OrderOld {
    private String type;
    private double weight;
    private double distance;

    public OrderOld(String type, double weight, double distance) {
        this.type = type; this.weight = weight; this.distance = distance;
    }

    public double getDeliveryFee() {
        if (type.equals("STANDARD"))      return weight * 3000 + distance * 500;
        else if (type.equals("EXPRESS"))  return (weight * 3000 + distance * 500) * 1.5;
        else if (type.equals("FRAGILE"))  return weight * 5000 + distance * 700 + 20000;
        throw new IllegalArgumentException("Loại đơn hàng không hợp lệ: " + type);
    }

    public String getLabel() {
        if (type.equals("STANDARD")) return "[THƯỜNG]";
        if (type.equals("EXPRESS"))  return "[HỎA TỐC]";
        if (type.equals("FRAGILE"))  return "[HÀNG DỄ VỠ]";
        return "[KHÔNG XÁC ĐỊNH]";
    }

    @Override
    public String toString() {
        return getLabel() + " | weight=" + weight + "kg, dist=" + distance
                + "km | fee=" + getDeliveryFee() + " VND";
    }
}

public class Main {
    public static void main(String[] args) {
        // --- Code gốc ---
        OrderOld[] oldOrders = {
            new OrderOld("STANDARD", 2.0, 10.0),
            new OrderOld("EXPRESS",  1.5,  5.0),
            new OrderOld("FRAGILE",  3.0, 20.0),
            new OrderOld("STANDARD", 5.0, 50.0),
        };

        System.out.println("======== TRƯỚC REFACTOR ========");
        for (OrderOld o : oldOrders) System.out.println(o);

        // --- Sau refactor (output giống hệt) ---
        Order[] newOrders = {
            new StandardOrder(2.0, 10.0),
            new ExpressOrder( 1.5,  5.0),
            new FragileOrder( 3.0, 20.0),
            new StandardOrder(5.0, 50.0),
        };

        System.out.println("\n======== SAU REFACTOR ========");
        for (Order o : newOrders) System.out.println(o);

        // --- Thêm loại mới Bulky: chỉ cần 1 class, không sửa gì cũ ---
        System.out.println("\n======== THÊM LOẠI MỚI: BULKY ========");
        Order bulky = new BulkyOrder(10.0, 30.0);
        System.out.println(bulky);

        System.out.println("\n--- So sánh công sức thêm loại mới ---");
        System.out.println("Thiết kế cũ : Phải sửa 2 chỗ trong class Order (getDeliveryFee + getLabel).");
        System.out.println("Thiết kế mới: Chỉ thêm 1 class BulkyOrder, không đụng code cũ. → OCP ✓");
    }
}
