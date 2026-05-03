import java.util.Scanner;
import java.util.ArrayList;
class Employee{
    protected String name;
    protected double baseSalary;
    public Employee(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }
    public double calculateBonus(){
        return baseSalary * 0.1;
    }
}
class Developer extends Employee {
    private int overtimeHours;

    public Developer(String name, double baseSalary, int overtimeHours) {
        super(name, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    @Override
    public double calculateBonus() {
        return (baseSalary * 0.1) + (overtimeHours * 200000);
    }
}

class Tester extends Employee {
    private int bugsFound;

    public Tester(String name, double baseSalary, int bugsFound) {
        super(name, baseSalary);
        this.bugsFound = bugsFound;
    }

    @Override
    public double calculateBonus() {
        return (baseSalary * 0.1) + (bugsFound * 50000);
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> lists  = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());


        for (int i = 0; i < n; i++){
            String line = sc.nextLine();

            String[] parts = line.split(" ");

            String type = parts[0];
            String name = parts[1];
            double salary = Double.parseDouble(parts[2]);

            if (type.equals("E")){
                lists.add(new Employee(name, salary));
            } else if (type.equals("D")) {
                int overtimeHours = Integer.parseInt(parts[3]);
                lists.add(new Developer(name, salary, overtimeHours));
            } else if (type.equals("T")) {
                int bugs = Integer.parseInt(parts[3]);
                lists.add(new Tester(name, salary, bugs));
            }
        }

        for (Employee emp: lists){
            System.out.println(emp.getName() + " - Bonus: " + emp.calculateBonus());

            if (emp instanceof Developer) {
                System.out.println("Tặng khóa học AWS");
            } else if (emp instanceof Tester) {
                System.out.println("Tặng tool Test");
            }
            System.out.println();
        }
        sc.close();
    }
}