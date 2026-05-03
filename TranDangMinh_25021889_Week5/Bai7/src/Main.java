import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap tep nguon: ");
        String sourcePath = sc.nextLine();
        System.out.println("nhap tep dich");
        String destPath = sc.nextLine();
        BufferedReader reader = null;
        PrintWriter writer = null;
        int lineCount = 0;
        try{
            reader  = new BufferedReader(new FileReader(sourcePath));
            writer = new PrintWriter(new FileWriter(destPath));
            String line;
            while(line = reader.readLine() != null){
                writer.println(line);
                lineCount ++;
            }
            System.out.println("So dong da sao chep: "+ lineCount);
        }catch (FileNotFoundException e){
            if (reader == null){
                System.out.println("khong thay source");
            }else{
                System.out.println("khong the tao file");
            }
        }catch (IOException e){
            System.out.println("I/O error");
            e.printStackTrace();
        }finally {
            System.out.println("dang dong cac tep");
            if (reader != null){
                try{
                    reader.close();
                }catch (IOException e){
                    System.out.println(" loi khi dang dong tep");
                    e.printStackTrace();
                }
            }
            if (writer != null ){
                writer.close();
            }
            sc.close();
        }
    }
}
