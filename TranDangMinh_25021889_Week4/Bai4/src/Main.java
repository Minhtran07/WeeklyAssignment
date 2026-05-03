//interface IData {
//    void show(); // Mặc định là public abstract
//}
//
//class DataManager implements IData {
//    // Cố tình KHÔNG ghi public
//    void show() {
//        System.out.println("Show Data");
//    }
//}
// lỗi xuất hiện khi biên dịch: Error: show() in DataManager cannot implement show() in IData
//attempting to assign weaker access privileges; was public
// sửa lỗi:
interface IData {
    void show();
}

class DataManager implements IData {
    public void show() {
        System.out.println("Show Data");
    }
}
public class Main {
    public static void main(String[] args){
        IData data = new DataManager();
        data.show();
    }
}
// khi implement 1 interface, nó bắt buộc ghi đè các phương thức abstract
// khi ghi đè không được phép thu hẹp phạm vi truy cập của phương thức đó so với lớp gốc
// trong interface mặc định là public
// trong DataManager nếu không ghi public sẽ mặc định là default
