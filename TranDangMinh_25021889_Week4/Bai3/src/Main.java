import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
interface  IWorkable{
    public void work();
}
abstract class Employee implements IWorkable{
    protected String id, name;
    protected double baseSalary;
    public Employee(String id, String name, double baseSalary){
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    abstract public double calculatePay();

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
class OfficeWorker extends Employee{
    public OfficeWorker(String id, String name,double baseSalary){
        super(id,name, baseSalary);
    }

    @Override
    public double calculatePay() {
        return baseSalary;
    }

    @Override
    public void work() {
        System.out.println("Soạn thảo văn bản");
    }
}
class Technician extends Employee{
    protected int overtimeHours;
    public Technician(String id, String name, double baseSalary, int overtimeHours){
        super(id, name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double calculatePay() {
        return baseSalary + overtimeHours * 20000;
    }

    @Override
    public void work() {
        System.out.println("Lắp đặt thiết bị");
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Employee> employeeList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();
            double baseSalary = sc.nextDouble();
            if (type.equals("O")) {
                employeeList.add(new OfficeWorker(id, name, baseSalary));
            } else if (type.equals("T")) {
                int overtimeHours = sc.nextInt();
                employeeList.add(new Technician(id, name, baseSalary, overtimeHours));
            }
        }
        System.out.println();
        double total = 0;
        for (Employee employee : employeeList) {
            total += employee.calculatePay();
            System.out.println(employee.getName() + " - Pay: " + employee.calculatePay());
            employee.work();
            System.out.println();
        }
        System.out.printf("Total Pay = %.1f", total);
        sc.close();
    }
}
