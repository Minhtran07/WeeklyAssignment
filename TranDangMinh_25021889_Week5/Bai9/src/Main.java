import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private double gpa;

    public Student(String id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student [ID: " + id + ", Name: " + name + ", GPA: " + gpa + "]";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = "students.dat";
        List<Student> studentList = new ArrayList<>();

        System.out.println("=== NHẬP DANH SÁCH SINH VIÊN ===");
        while (true) {
            System.out.print("Nhập ID (Hoặc gõ 'END' để dừng): ");
            String id = scanner.nextLine();

            if (id.equalsIgnoreCase("END")) {
                break;
            }

            System.out.print("Nhập tên sinh viên: ");
            String name = scanner.nextLine();

            System.out.print("Nhập GPA: ");
            double gpa = 0;
            try {
                gpa = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: GPA phải là một số! Dữ liệu sinh viên này sẽ không được lưu.");
                continue;
            }

            studentList.add(new Student(id, name, gpa));
        }

        System.out.println("\n=== ĐANG GHI DỮ LIỆU RA TỆP ===");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            for (Student student : studentList) {
                oos.writeObject(student);
            }
            System.out.println("Đã ghi thành công vào tệp: " + fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Lỗi: Không thể tạo hoặc tìm thấy tệp để ghi.");
        } catch (IOException e) {
            System.out.println("Lỗi I/O trong quá trình ghi tệp.");
            e.printStackTrace();
        }
        System.out.println("\n=== ĐỌC DỮ LIỆU TỪ TỆP ===");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            while (true) {
                Student student = (Student) ois.readObject();
                System.out.println(student.toString());
            }
        } catch (EOFException e) {
            System.out.println("-> (Đã đọc xong toàn bộ danh sách)");
        } catch (ClassNotFoundException e) {
            System.out.println("Lỗi: Không tìm thấy định nghĩa lớp Student.");
        } catch (FileNotFoundException e) {
            System.out.println("Lỗi: Tệp không tồn tại để đọc.");
        } catch (IOException e) {
            System.out.println("Lỗi I/O trong quá trình đọc tệp.");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}