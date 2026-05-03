class Person{
    public String name;
    public String dob;
    public Person(String name){
        this.name = name;
        System.out.println("1. Person is created");
    }
}
class Employee extends Person{
    public double salary;
    public Employee(String name){
        super(name);
        System.out.println("2. Employee is created");
    }
}
class Manager extends Employee{
    public String department;
    public Manager(String name){
        super(name);
        System.out.println("3. Manager is created");
    }
}
public class Main {
    public static void main(String[] args){
        Manager m = new Manager("minh");
    }
}
