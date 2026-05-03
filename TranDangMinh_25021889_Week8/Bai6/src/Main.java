// ============================================================
// BÀI 6: THE GOD CLASS – StudentManager
// ============================================================
//
// Các nhiệm vụ mà StudentManager đang đảm nhận:
//   1. Lưu thông tin sinh viên (studentId, name, gpa)
//   2. Lưu thông tin môn học   (courseId, courseName, credits)
//   3. Lưu điểm số            (midtermScore, finalScore, assignmentScore)
//   4. Tính điểm tổng kết     (calculateFinalGrade)
//   5. Xác định học lực       (getAcademicStatus)
//   6. In bảng điểm           (printTranscript)
//
// Giải pháp: Extract Class → tách thành Student, Course, Grade.
// printTranscript() giữ nguyên output, chỉ uỷ thác sang các class con.
//
// Câu 3 – TeachingAssistant:
//   TA có id và name nhưng KHÔNG có gpa → không nên kế thừa Student (vì
//   kế thừa kéo theo gpa không cần thiết, vi phạm LSP).
//   Giải pháp: Tạo abstract class Person chứa id và name; Student và
//   TeachingAssistant đều kế thừa Person.
// ============================================================

// ===== Abstract base: chỉ chứa id và name =====
abstract class Person {
    protected final String id;
    protected final String name;

    public Person(String id, String name) {
        this.id = id; this.name = name;
    }
    public String getId()   { return id; }
    public String getName() { return name; }
}

// ===== Student: kế thừa Person, thêm gpa =====
class Student extends Person {
    private final double gpa;

    public Student(String id, String name, double gpa) {
        super(id, name);
        this.gpa = gpa;
    }
    public double getGpa() { return gpa; }
}

// ===== TeachingAssistant: kế thừa Person, không có gpa =====
class TeachingAssistant extends Person {
    private final String department;

    public TeachingAssistant(String id, String name, String department) {
        super(id, name);
        this.department = department;
    }
    public String getDepartment() { return department; }
}

// ===== Course: chỉ chứa thông tin môn học =====
class Course {
    private final String courseId;
    private final String courseName;
    private final int credits;

    public Course(String courseId, String courseName, int credits) {
        this.courseId = courseId; this.courseName = courseName; this.credits = credits;
    }
    public String getCourseId()   { return courseId; }
    public String getCourseName() { return courseName; }
    public int getCredits()       { return credits; }
}

// ===== Grade: chứa điểm số và logic tính toán =====
class Grade {
    private final double midtermScore;
    private final double finalScore;
    private final double assignmentScore;

    public Grade(double assignmentScore, double midtermScore, double finalScore) {
        this.assignmentScore = assignmentScore;
        this.midtermScore    = midtermScore;
        this.finalScore      = finalScore;
    }

    public double getMidtermScore()    { return midtermScore; }
    public double getFinalScore()      { return finalScore; }
    public double getAssignmentScore() { return assignmentScore; }

    public double calculateFinalGrade() {
        return assignmentScore * 0.2 + midtermScore * 0.3 + finalScore * 0.5;
    }

    public String getAcademicStatus() {
        double grade = calculateFinalGrade();
        if (grade >= 8.5) return "Giỏi";
        if (grade >= 7.0) return "Khá";
        if (grade >= 5.5) return "Trung bình";
        return "Yếu";
    }
}

// ===== Transcript: in bảng điểm, uỷ thác sang Student/Course/Grade =====
class Transcript {
    private final Student student;
    private final Course  course;
    private final Grade   grade;

    public Transcript(Student student, Course course, Grade grade) {
        this.student = student; this.course = course; this.grade = grade;
    }

    // Output giống hệt printTranscript() của code gốc
    public void printTranscript() {
        System.out.println("Sinh viên: " + student.getName() + " (" + student.getId() + ")");
        System.out.println("Môn học: " + course.getCourseName()
                + " (" + course.getCourseId() + ") - " + course.getCredits() + " tín chỉ");
        System.out.println("Điểm GK: " + grade.getMidtermScore()
                + " | Điểm CK: " + grade.getFinalScore()
                + " | Điểm BT: " + grade.getAssignmentScore());
        System.out.printf("Điểm tổng kết: %.1f - Học lực: %s%n",
                grade.calculateFinalGrade(), grade.getAcademicStatus());
    }
}

public class Main {
    public static void main(String[] args) {
        Student student = new Student("SV001", "Tran Dang Minh", 3.5);
        Course  course  = new Course("IT101", "Lập trình Java", 3);
        Grade   grade   = new Grade(8.0, 7.5, 9.0); // assignment, midterm, final

        Transcript transcript = new Transcript(student, course, grade);

        System.out.println("=== BẢNG ĐIỂM ===");
        transcript.printTranscript();

        System.out.println("\n=== TEACHING ASSISTANT ===");
        TeachingAssistant ta = new TeachingAssistant("TA001", "Nguyen Van B", "CNTT");
        System.out.println("TA: " + ta.getName() + " | Khoa: " + ta.getDepartment());
        // TA không có gpa → thiết kế rõ ràng, không bị lẫn lộn với Student
    }
}
