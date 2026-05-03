class MathUtils{
    public int sum(int a, int b){
        return a+b;
    }
}
class AdvancedMath extends MathUtils{
    @Override
    public int sum(int a, int b) {
        return a+b+10;
    }
    public double sum(double a, double b){
        return a+b;
    }
}
public class Main {
    public static void main(String[] args){
        MathUtils m = new AdvancedMath();
        System.out.println(m.sum(5, 5));
        // ket qua = 20, do tham chieu m co kieu du lieu MathUtils nhung tro toi AdvancedMath
        // do co override tu lop cha, co che dynamic binding nhin truc tiep vao kieu cua doi tuong thuc te la AdvancedMath
        //System.out.println(m.sum(5.5, 5.5));
        // xay ra loi vi khi khai bao MathUtils, bien dich nhin vao lop MathUtils de xem quyet dinh phuong thuc duoc goi
        // trong MathUtils chi co ham sum(int a, int b) ko co sum(double ...) ma vua overload o lop con
    }


}
