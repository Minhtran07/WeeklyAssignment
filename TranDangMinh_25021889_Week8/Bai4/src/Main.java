// ============================================================
// BÀI 4: REFACTOR WITH "SMALL STEPS" – Parking Receipt
// ============================================================
// Các bước refactor:
//   Bước 1: Extract Method – tách calculateFee() và calculateBonusPoints()
//            từ receipt() ra ParkingTicket.
//   Bước 2: Move Method – logic phí/điểm thuộc về ticket, không phải customer.
//   Bước 3: Replace Temp with Query – dùng method thay biến tạm.
//   Bước 4: Replace Conditional with Polymorphism – xoá switch bằng lớp con
//            Car, Bike, Truck mỗi lớp tự tính phí và điểm.
// ============================================================

import java.util.ArrayList;
import java.util.List;

// ===== SAU REFACTOR BƯỚC 4: Polymorphism =====

abstract class Vehicle {
    private final String plate;
    public Vehicle(String plate) { this.plate = plate; }
    public String getPlate() { return plate; }

    // Mỗi lớp con tự định nghĩa phí và điểm
    public abstract double calculateFee(int hours);
    public abstract int calculateBonusPoints(int hours);
}

class CarVehicle extends Vehicle {
    public CarVehicle(String plate) { super(plate); }

    @Override
    public double calculateFee(int hours) {
        double fee = 10;
        if (hours > 2) fee += (hours - 2) * 3;
        return fee;
    }

    @Override
    public int calculateBonusPoints(int hours) { return 1; }
}

class BikeVehicle extends Vehicle {
    public BikeVehicle(String plate) { super(plate); }

    @Override
    public double calculateFee(int hours) {
        double fee = 5;
        if (hours > 3) fee += (hours - 3) * 2;
        return fee;
    }

    @Override
    public int calculateBonusPoints(int hours) { return 1; }
}

class TruckVehicle extends Vehicle {
    public TruckVehicle(String plate) { super(plate); }

    @Override
    public double calculateFee(int hours) {
        return 15 + hours * 4;
    }

    @Override
    public int calculateBonusPoints(int hours) {
        return hours > 5 ? 2 : 1;
    }
}

class ParkingTicket {
    private final Vehicle vehicle;
    private final int hours;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
    }

    public Vehicle getVehicle() { return vehicle; }
    public int getHours()       { return hours; }

    // Replace Temp with Query: fee và bonusPoints là query, không phải temp var
    public double getFee()          { return vehicle.calculateFee(hours); }
    public int getBonusPoints()     { return vehicle.calculateBonusPoints(hours); }
}

class ParkingCustomer {
    private final String name;
    private final List<ParkingTicket> tickets = new ArrayList<>();

    public ParkingCustomer(String name) { this.name = name; }

    public void addTicket(ParkingTicket ticket) { tickets.add(ticket); }

    // receipt() sau refactor: chỉ ghép chuỗi, không chứa logic tính toán
    public String receipt() {
        double totalFee    = 0;
        int bonusPoints    = 0;
        String result      = "Parking Receipt for " + name + "\n";

        for (ParkingTicket ticket : tickets) {
            totalFee    += ticket.getFee();
            bonusPoints += ticket.getBonusPoints();
            result      += "\t" + ticket.getVehicle().getPlate() + "\t" + ticket.getFee() + "\n";
        }

        result += "Total fee is " + totalFee + "\n";
        result += "You earned " + bonusPoints + " bonus points";
        return result;
    }
}

// ===== CODE GỐC (TRƯỚC refactor) để đối chiếu output =====
class VehicleOld {
    static final int CAR = 0, BIKE = 1, TRUCK = 2;
    private final String plate;
    private final int type;
    public VehicleOld(String plate, int type) { this.plate = plate; this.type = type; }
    public String getPlate() { return plate; }
    public int getType()     { return type; }
}

class ParkingTicketOld {
    private final VehicleOld vehicle;
    private final int hours;
    public ParkingTicketOld(VehicleOld vehicle, int hours) { this.vehicle = vehicle; this.hours = hours; }
    public VehicleOld getVehicle() { return vehicle; }
    public int getHours()          { return hours; }
}

class ParkingCustomerOld {
    private final String name;
    private final List<ParkingTicketOld> tickets = new ArrayList<>();
    public ParkingCustomerOld(String name) { this.name = name; }
    public void addTicket(ParkingTicketOld t) { tickets.add(t); }

    public String receipt() {
        double totalFee = 0;
        int bonusPoints = 0;
        String result = "Parking Receipt for " + name + "\n";
        for (ParkingTicketOld each : tickets) {
            double thisFee = 0;
            switch (each.getVehicle().getType()) {
                case VehicleOld.CAR:
                    thisFee += 10;
                    if (each.getHours() > 2) thisFee += (each.getHours() - 2) * 3;
                    break;
                case VehicleOld.BIKE:
                    thisFee += 5;
                    if (each.getHours() > 3) thisFee += (each.getHours() - 3) * 2;
                    break;
                case VehicleOld.TRUCK:
                    thisFee += 15 + each.getHours() * 4;
                    break;
            }
            totalFee += thisFee;
            bonusPoints++;
            if (each.getVehicle().getType() == VehicleOld.TRUCK && each.getHours() > 5) bonusPoints++;
            result += "\t" + each.getVehicle().getPlate() + "\t" + thisFee + "\n";
        }
        result += "Total fee is " + totalFee + "\n";
        result += "You earned " + bonusPoints + " bonus points";
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        // --- Code gốc ---
        ParkingCustomerOld oldCustomer = new ParkingCustomerOld("Alice");
        oldCustomer.addTicket(new ParkingTicketOld(new VehicleOld("51A-001", VehicleOld.CAR),   4));
        oldCustomer.addTicket(new ParkingTicketOld(new VehicleOld("59X-002", VehicleOld.BIKE),  1));
        oldCustomer.addTicket(new ParkingTicketOld(new VehicleOld("51C-003", VehicleOld.TRUCK), 6));

        System.out.println("======== TRƯỚC REFACTOR ========");
        System.out.println(oldCustomer.receipt());

        // --- Code sau refactor ---
        ParkingCustomer newCustomer = new ParkingCustomer("Alice");
        newCustomer.addTicket(new ParkingTicket(new CarVehicle("51A-001"),   4));
        newCustomer.addTicket(new ParkingTicket(new BikeVehicle("59X-002"),  1));
        newCustomer.addTicket(new ParkingTicket(new TruckVehicle("51C-003"), 6));

        System.out.println("\n======== SAU REFACTOR ========");
        System.out.println(newCustomer.receipt());
    }
}
