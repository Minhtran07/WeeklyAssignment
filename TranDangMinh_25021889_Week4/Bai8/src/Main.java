import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
interface WifiConnect{
    void connectWifi();
}
interface Adjustable{
    void adjustLevel(int level);
}
abstract class SmartDevice{
    protected String id;
    protected String name;
    protected boolean status;
    public SmartDevice(String id, String name){
        this.id = id;
        this.name= name;
        this.status = true;
    }

    public String getName() {
        return name;
    }
    public void turnOff(){
        status = false;
        System.out.println(this.name + " turned off");
    }
}
class SmartLight extends SmartDevice implements Adjustable{
    public SmartLight(String id, String name){
        super(id,name);
    }

    @Override
    public void adjustLevel(int level) {
        System.out.println(name + " adjust brightness to " + level + " level");
    }
}
class SmartAC extends SmartDevice implements WifiConnect{
    public SmartAC(String id, String name){
        super(id, name);
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " connected to wifi");
    }
}
class SmartSpeaker extends SmartDevice implements WifiConnect, Adjustable{
    public SmartSpeaker(String id, String name){
        super(id, name);
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " connected to wifi");
    }

    @Override
    public void adjustLevel(int level) {
        System.out.println(name + " adjust volume to " + level + " level");
    }
}
class SmartCurtain extends SmartDevice implements Adjustable{
    public SmartCurtain(String id, String name){
        super(id, name);
    }

    @Override
    public void adjustLevel(int level) {
        System.out.println(name = " adjusting to " + level);
    }
}
class Hub{
    private List<SmartDevice> deviceList;
    public Hub(){
        this.deviceList = new ArrayList<>();
    }
    public void addDevice(SmartDevice device){
        deviceList.add(device);
    }
    public void turnOffAll(){
        System.out.println("Turn off all devices");
        for (SmartDevice device : deviceList){
            device.turnOff();
        }
    }
    public void setupWifi(){
        System.out.println("Setup Wifi");
        for (SmartDevice device: deviceList){
            if (device instanceof WifiConnect){
                WifiConnect wifiDevice = (WifiConnect) device;
                wifiDevice.connectWifi();
            }
        }
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Hub hub = new Hub();
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i<n; i++){
            String type = sc.next();
            String id = sc.next();
            String name = sc.next();
            if (type.equals("L")){
                hub.addDevice(new SmartLight(id, name));
            } else if (type.equals("AC")) {
                hub.addDevice(new SmartAC(id,name));
            } else if (type.equals("S")) {
                hub.addDevice(new SmartSpeaker(id,name));
            } else if (type.equals("C")) {
                hub.addDevice(new SmartCurtain(id,name));
            }
        }
        hub.turnOffAll();
        hub.setupWifi();
        sc.close();
    }
}
