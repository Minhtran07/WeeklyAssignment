// ============================================================
// BÀI 3: REFACTOR THEO TỪNG "SMALL STEPS"
// ============================================================
//
// Vấn đề 1: fuelLevel & batteryPercent
//   - Cả hai trường đều nằm trong Vehicle, nhưng mỗi trường chỉ dùng cho
//     một số loại xe cụ thể. ElectricCar có fuelLevel thừa; MotorBike/Car
//     có batteryPercent thừa. Đây là smell "Refused Bequest" / "Speculative Generality".
//   - Giải pháp: Tách thành 2 interface riêng (FuelPowered, ElectricPowered)
//     và chỉ implement ở lớp con phù hợp.
//
// Vấn đề 2: getInfo() bị lặp lại
//   - Mỗi lớp con override getInfo() và chỉ thay cái tên loại xe (prefix).
//     Phần "[plate] - brand" giống hệt nhau → vi phạm DRY.
//   - Giải pháp: Kéo phần chung lên Vehicle, dùng abstract method getTypeName()
//     để mỗi lớp con chỉ cần cung cấp tên loại xe.
// ============================================================

abstract class Vehicle {
    protected final String plate;
    protected final String brand;

    public Vehicle(String plate, String brand) {
        this.plate = plate;
        this.brand = brand;
    }

    // Template Method: mỗi lớp con chỉ cần cho biết tên loại xe
    protected abstract String getTypeName();

    // getInfo() dùng chung, không lặp lại ở lớp con
    public String getInfo() {
        return getTypeName() + " [" + plate + "] - " + brand;
    }
}

// Interface cho xe dùng xăng
interface FuelPowered {
    void refuel(double liters);
    double getFuelLevel();
}

// Interface cho xe điện
interface ElectricPowered {
    void charge(int percent);
    int getBatteryPercent();
}

class MotorBike extends Vehicle implements FuelPowered {
    private double fuelLevel;

    public MotorBike(String plate, String brand) { super(plate, brand); }

    @Override protected String getTypeName() { return "Xe máy"; }

    @Override public void refuel(double liters) { fuelLevel += liters; }
    @Override public double getFuelLevel() { return fuelLevel; }
}

class Car extends Vehicle implements FuelPowered {
    private double fuelLevel;

    public Car(String plate, String brand) { super(plate, brand); }

    @Override protected String getTypeName() { return "Ô tô"; }

    @Override public void refuel(double liters) { fuelLevel += liters; }
    @Override public double getFuelLevel() { return fuelLevel; }
}

class ElectricCar extends Vehicle implements ElectricPowered {
    private int batteryPercent;

    public ElectricCar(String plate, String brand) { super(plate, brand); }

    @Override protected String getTypeName() { return "Xe điện"; }

    @Override public void charge(int percent) { batteryPercent += percent; }
    @Override public int getBatteryPercent() { return batteryPercent; }
}

public class Main {
    public static void main(String[] args) {
        MotorBike bike     = new MotorBike("59X1-1234", "Honda");
        Car car            = new Car("51F-56789", "Toyota");
        ElectricCar evCar  = new ElectricCar("51H-99999", "VinFast");

        // Gọi getInfo() cho tất cả – output giống code gốc
        Vehicle[] vehicles = { bike, car, evCar };
        for (Vehicle v : vehicles) {
            System.out.println(v.getInfo());
        }

        // Demo riêng biệt cho fuel/battery
        bike.refuel(5.0);
        System.out.println("Fuel bike: " + bike.getFuelLevel() + "L");

        car.refuel(30.0);
        System.out.println("Fuel car: " + car.getFuelLevel() + "L");

        evCar.charge(40);
        System.out.println("Battery EV: " + evCar.getBatteryPercent() + "%");
    }
}
