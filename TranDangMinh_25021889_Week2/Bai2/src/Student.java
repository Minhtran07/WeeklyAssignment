
public class Student {
    private String id;
    private String name;
    private String email;
    private double gpa;
    // Constructor không tham số
    public Student(){
        this.id = "Unknown";
        this.name  = "New student";
        this.email = "New@gmail.com";
        this.gpa = 0.0;
    }
    // Constructor có tham số(id, name)
    public Student(String id, String name){
        this.id = id;
        this.name = name;
        this.email = "New@gmail.com";
        this.gpa = 0.0;
    }
    // Có đầy đủ tham số (Copy constructor).
    public Student(Student other){
        this.id = other.id;
        this.name = other.name;
        this.email = other.email;
        this.gpa = other.gpa;
    }
    public void setGpa(double gpa){
        if (gpa >= 0 && gpa <= 4.0){
            this.gpa = gpa;
        }
        else{
            System.out.println("Gpa phai trong khoang 0.0 den 4.0");
        }
    }
    public void setName(String name){
        this.name = name;
    }
    public void setId(String id){
        this.id = id;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void displayInfo(){
        System.out.println("Student ID: " + id + ", Name: " + name + ", Email: " + email + ", GPA: " + gpa);

    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.displayInfo();
        Student s2 = new Student("25021889", "TranDangMinh");
        s2.displayInfo();
        Student s3 = new Student(s2);
        s3.setName("Ban sao cua Minh");
        s3.setGpa(3.82);
        s3.displayInfo();
        s2.setGpa(3.5);
        s3.setGpa(-1.0);
        s1.setGpa(5.0);
    }


}
