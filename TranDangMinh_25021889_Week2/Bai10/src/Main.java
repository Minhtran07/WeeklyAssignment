
class SmartLight {
    private String id, name;
    private int brightness;
    public SmartLight(String id, String name, int brightness) {
        this.id = id;
        this.name = name;
        this.brightness = brightness;
    }
    public SmartLight(String id, String name) {
        this(id, name, 50);
    }

    public String getName() {
        return name;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }
    public void setBrightness(String preset) {
        if (preset.equals("MAX")) this.setBrightness(100);
        else if (preset.equals("MIN")) this.setBrightness(10);
        else if (preset.equals("ECO")) this.setBrightness(30);
    }
    public void connectToHub(CentralHub hub) {
        hub.registerDevice(this);
    }

    public int getBrightness() {
        return brightness;
    }
}
class CentralHub {
    public void registerDevice(SmartLight light) {
        System.out.println("HUB đang kết nối với thiết bị: " + light.getName());
    }
}
public class Main {
    public static void main(String[] args) {
        CentralHub hub = new CentralHub();
        SmartLight l1 = new SmartLight("L01", "Den Phong Khach", 80);
        SmartLight l2 = new SmartLight("L02", "Den Phong Ngu");
        l2.setBrightness("ECO");
        l1.connectToHub(hub);
        l2.connectToHub(hub);
        System.out.println(l2.getBrightness());
        System.out.println(l1.getBrightness());
    }
}