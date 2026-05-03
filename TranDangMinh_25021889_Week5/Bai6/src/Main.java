import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("nhap so a: ");
            int a = sc.nextInt();
            System.out.println("nhap so b: ");
            int b = sc.nextInt();
            int res = a/b;
            System.out.println("ket qua: " + res);

        }catch(InputMismatchException e ){
            System.out.println("nhap so nguyen");
        }catch (ArithmeticException e){
                System.out.println("khong the chia cho 0");
        }finally {
            System.out.println("done");
            sc.close();
        }
    }
}
