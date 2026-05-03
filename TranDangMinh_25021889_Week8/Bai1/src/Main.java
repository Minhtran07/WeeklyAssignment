// ============================================================
// BÀI 1: THE SMELL HUNTER
// ============================================================

// ===== ĐOẠN A =====
// Smell: Mysterious Name – tên biến/tham số viết tắt (t, h, r, m, f) khó hiểu.
// Vấn đề: Người đọc không biết t là loại gì, h là gì → khó bảo trì, dễ sai.
// Kỹ thuật: Rename Variable / Rename Parameter
class FeeCalculator {
    public double calculateFee(String type, int hours, double rate, boolean isMember) {
        double fee = hours * rate;
        if (isMember) fee = fee * 0.9;
        return fee;
    }
}

// ===== ĐOẠN B =====
// Smell: Large Class / God Class – UserService đảm nhận quá nhiều trách nhiệm:
//   tìm user, gửi 2 loại email, render profile, export CSV.
// Vấn đề: Vi phạm SRP. Thay đổi logic email ảnh hưởng cả class; khó test riêng lẻ.
// Kỹ thuật: Extract Class → tách thành UserRepository, UserEmailService, UserPresenter.
class User {
    private final int id;
    private final String name;
    private final String email;
    public User(int id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }
    public int getId()     { return id; }
    public String getName()  { return name; }
    public String getEmail() { return email; }
}

class UserRepository {
    public User findById(int id) {
        return new User(id, "Nguyen Van A", "a@example.com");
    }
}

class UserEmailService {
    public void sendWelcomeEmail(User user) {
        System.out.println("[Email] Chào mừng " + user.getName() + " <" + user.getEmail() + ">");
    }
    public void sendPasswordResetEmail(User user) {
        System.out.println("[Email] Reset mật khẩu cho " + user.getEmail());
    }
}

class UserPresenter {
    public void renderUserProfile(User user) {
        System.out.println("[Profile] ID=" + user.getId() + " | " + user.getName());
    }
    public String exportUserToCsv(User user) {
        return user.getId() + "," + user.getName() + "," + user.getEmail();
    }
}

// ===== ĐOẠN C =====
// Smell: Switch Statement / Long Method – chuỗi if-else theo loại hình dạng.
// Vấn đề: Mỗi khi thêm hình mới phải sửa getArea(); dùng String dễ sai chính tả.
//   Vi phạm OCP (Open/Closed Principle).
// Kỹ thuật: Replace Conditional with Polymorphism + Extract Class
interface Shape {
    double getArea();
}

class Rectangle implements Shape {
    private final double width, height;
    public Rectangle(double width, double height) { this.width = width; this.height = height; }
    @Override public double getArea() { return width * height; }
}

class Triangle implements Shape {
    private final double base, height;
    public Triangle(double base, double height) { this.base = base; this.height = height; }
    @Override public double getArea() { return 0.5 * base * height; }
}

class Circle implements Shape {
    private static final double PI = 3.14159;
    private final double radius;
    public Circle(double radius) { this.radius = radius; }
    @Override public double getArea() { return PI * radius * radius; }
}

// ===== ĐOẠN D =====
// Smell: Data Clumps – các trường authorEmail, authorName, authorPhone, authorAddress
//   luôn xuất hiện cùng nhau nhưng rải rác trong Report.
// Vấn đề: Thêm trường tác giả mới (vd: authorFax) phải sửa Report;
//   khái niệm "Author" bị tan chảy vào Report.
// Kỹ thuật: Extract Class → tạo lớp Author
class Author {
    private final String name;
    private final String email;
    private final String phone;
    private final String address;
    public Author(String name, String email, String phone, String address) {
        this.name = name; this.email = email; this.phone = phone; this.address = address;
    }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getPhone()   { return phone; }
    public String getAddress() { return address; }
}

class Report {
    private final String title;
    private final String content;
    private final Author author;
    public Report(String title, String content, Author author) {
        this.title = title; this.content = content; this.author = author;
    }
    public String getTitle()   { return title; }
    public String getContent() { return content; }
    public Author getAuthor()  { return author; }
}

// ===== MAIN: demo output =====
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ĐOẠN A: FeeCalculator (Rename) ===");
        FeeCalculator calc = new FeeCalculator();
        System.out.println("Phí thường: " + calc.calculateFee("hourly", 5, 20.0, false)); // 100.0
        System.out.println("Phí member: " + calc.calculateFee("hourly", 5, 20.0, true));  // 90.0

        System.out.println("\n=== ĐOẠN B: UserService → 3 class (Extract Class) ===");
        UserRepository repo = new UserRepository();
        UserEmailService emailSvc = new UserEmailService();
        UserPresenter presenter = new UserPresenter();
        User user = repo.findById(1);
        emailSvc.sendWelcomeEmail(user);
        emailSvc.sendPasswordResetEmail(user);
        presenter.renderUserProfile(user);
        System.out.println("CSV: " + presenter.exportUserToCsv(user));

        System.out.println("\n=== ĐOẠN C: Shape Polymorphism (Replace Conditional) ===");
        Shape[] shapes = { new Rectangle(4, 5), new Triangle(3, 6), new Circle(7) };
        for (Shape s : shapes) {
            System.out.printf("%s area = %.5f%n", s.getClass().getSimpleName(), s.getArea());
        }

        System.out.println("\n=== ĐOẠN D: Report + Author (Extract Class) ===");
        Author author = new Author("Tran Dang Minh", "minh@example.com", "0123456789", "HCM");
        Report report = new Report("Báo cáo Q1", "Nội dung...", author);
        System.out.println("Báo cáo : " + report.getTitle());
        System.out.println("Tác giả : " + report.getAuthor().getName()
                + " | " + report.getAuthor().getEmail()
                + " | " + report.getAuthor().getPhone()
                + " | " + report.getAuthor().getAddress());
    }
}
