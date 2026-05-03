import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Student {
    private String id;
    private String name;
    private double gpa;

    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public double getGpa() { return gpa; }

    @Override
    public String toString() {
        return id + " " + name + " " + gpa;
    }
}
@FunctionalInterface
interface Operation<T>{
    T execute(T a, T b);
}

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++){
            String[] parts = sc.nextLine().split(" ");
            String id = parts[0];
            String name = parts[1];
            double gpa = Double.parseDouble(parts[2]);
            studentList.add(new Student(id,name,gpa));
        }
        studentList.removeIf(student -> student.getGpa()<5.0);
        System.out.println("After removing gpa < 5.0: ");
        // student -> System.out.println(student)
        studentList.forEach(System.out::println);
        studentList.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
        System.out.println("After sorting by name");
        //student -> System.out.println(student)
        studentList.forEach(System.out::println);
        Operation<Double> add = (a,b) -> a + b;
        Operation<Double> subtract = (a, b) -> a - b;
        Operation<Double> multiply = (a, b) -> a * b;
        Operation<Double> divide = (a, b) -> a / b;
        sc.close();
    }
}
