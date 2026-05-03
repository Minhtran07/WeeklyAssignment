import java.util.Scanner;
abstract class Employee{
    protected String name;
    protected String dob;
    protected String employeeId;
    public Employee(String name, String dob, String employeeId) {
        this.name = name;
        this.dob = dob;
        this.employeeId = employeeId;
    }
    public Employee(String name){
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract double calculateSalary();
    public abstract String getEmployeeType();
}
class FullTimeEmployee extends Employee{
    private double baseSalary;
    private double bonus;
    private double penalty;
    public FullTimeEmployee(String name, double baseSalary, double bonus, double penalty){
        super(name);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
        this.penalty = penalty;
    }
    @Override
    public double calculateSalary(){
        return baseSalary + (bonus - penalty);
    }
    @Override
    public String getEmployeeType(){
        return "Full-time";
    }
}
class PartTimeEmployee extends Employee {
    private double workingHours;
    private double hourlyRate;

    public PartTimeEmployee(String name, double workingHours, double hourlyRate) {
        super(name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    @Override
    public String getEmployeeType() {
        return "Part-time";
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            int firstQuote = line.indexOf('"');
            int lastQuote = line.lastIndexOf('"');
            char type = line.charAt(0);
            String name = line.substring(firstQuote + 1, lastQuote);
            String[] params = line.substring(lastQuote + 1).trim().split("\\s+");
            if (type == 'F') {
                double baseSalary = Double.parseDouble(params[0]);
                double bonus = Double.parseDouble(params[1]);
                double penalty = Double.parseDouble(params[2]);
                employees[i] = new FullTimeEmployee(name, baseSalary, bonus, penalty);
            } else if (type == 'P') {
                double workingHours = Double.parseDouble(params[0]);
                double hourlyRate = Double.parseDouble(params[1]);
                employees[i] = new PartTimeEmployee(name, workingHours, hourlyRate);
            }
        }
        System.out.println();
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp.getName() + " - " + emp.getEmployeeType() + " - " + emp.calculateSalary());
            }
        }
        sc.close();
    }
}
