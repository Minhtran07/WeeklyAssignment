import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap ten tep (VD: numbers.dat):");
        String fileName = sc.nextLine();

        System.out.println("Nhap so luong so nguyen n:");
        int n = 0;

        try {
            n = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: n phai la so nguyen");
            sc.close();
            return;
        }

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {

            for (int i = 0; i < n; i++) {
                System.out.println("Nhap so thu " + (i + 1) + ": ");
                int num = sc.nextInt();
                dos.writeInt(num);
            }

            System.out.println("Ghi tệp thành công!");

        } catch (IOException e) {
            System.out.println("Lỗi I/O: Không thể ghi tệp!");
            e.printStackTrace();
        } catch (InputMismatchException e) {
            System.out.println("Lỗi: Bạn vừa nhập vào không phải là số nguyên!");
        } finally {
            sc.close();
        }
    }
}