import java.util.Scanner;

abstract class Room{
    protected int nights;
    protected long price;
    public Room(int nights, long price){
        this.nights = nights;
        this.price = price;
    }
    public abstract long caculatePrice();
}
class Standard extends Room{
    public Standard(int nights,long price){
        super(nights, 500000);
    }

    @Override
    public long caculatePrice() {
        long StandardTotal =(long) nights * price;
        if (nights > 3){
            return (long) (StandardTotal * 0.95);
        }
        return StandardTotal;
    }
}
class VIP extends Room{
    public VIP(int nights, long price){
        super(nights, 2000000);
    }

    @Override
    public long caculatePrice() {
        long VIPTotal = (long) nights * price;
        return (long) VIPTotal;
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(" ");
        String type = parts[0];
        int nights = Integer.parseInt(parts[1]);
        Room room = null;
        if (type.equals("S")){
            room = new Standard(nights, 500000);
        } else if (type.equals("V")) {
            room = new VIP(nights, 2000000);
        }
        if (room != null){
            System.out.println(room.caculatePrice());
        }
    }
}
