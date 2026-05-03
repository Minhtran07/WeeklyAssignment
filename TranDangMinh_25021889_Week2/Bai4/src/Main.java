class MyDate{
    public int day, month, year;
    public MyDate(int day,int month,int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public MyDate(MyDate other){
        this.day = other.day;
        this.month = other.month;
        this.year = other.year;
    }
    @Override
    public String toString(){
        return day + "/" + month + "/" + year;
    }
}
class Employee{
    public String name;
    public MyDate birthday;
    public  Employee(String name, MyDate birthday){
        this.name = name;
        this.birthday = birthday;
    }
    public  Employee(Employee other){
        this.name = other.name;
        this.birthday = new MyDate(other.birthday);

    }
}
public class Main {
    public static void main(String[] args){
        MyDate date1 = new MyDate(16,6,2007);
        Employee emp1 = new Employee("Minh", date1);
        Employee emp2 = new Employee(emp1);
        emp1.birthday.day = 26;
        emp1.birthday.month = 11;
        emp1.birthday.year = 2007;
        System.out.println("ngay sinh cua emp1 sau khi sua la " + emp1.birthday);
        System.out.println("ngay sinh cua emp2 la " + emp2.birthday);
    }
}
