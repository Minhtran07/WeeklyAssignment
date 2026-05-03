import java.util.Scanner;

abstract class Robot{
    private int Id;
    private String modelName;
    private int batteryLevel;
    public Robot(int Id, String modelName){
        this.Id = Id;
        this.modelName = modelName;
        this.batteryLevel = 0;
    }
    public void chargeBattery(){
        this.batteryLevel = 100;
    }
    public final void showIdentity(){
        System.out.println("Id: "+ Id +" modelName: "+modelName );
    }
    public String getModelName() {
        return modelName;
    }
    public abstract void performMainTask();
}
interface Flyable{
    void fly();
}
interface Swimmable{
    void swim();
}
interface GPS{
    void getCoordinates();
}
class DroneRobot extends Robot implements Flyable, GPS{
    public DroneRobot(int Id, String modelName){
        super(Id, modelName);
    }

    @Override
    public void performMainTask() {
        System.out.println(getModelName() + " performing main task");
    }

    @Override
    public void fly() {
        System.out.println(getModelName() + " flying");
    }

    @Override
    public void getCoordinates() {
        System.out.println(getModelName() + " getting coordinates");
    }
}
class FishRobot extends Robot implements Swimmable{
    public FishRobot(int Id , String modelName){
        super(Id, modelName);
    }

    @Override
    public void performMainTask() {
        System.out.println(getModelName() + " performing main task");
    }

    @Override
    public void swim() {
        System.out.println(getModelName() +" swimming");
    }
}
class AmphibiousRobot extends Robot implements Flyable, Swimmable, GPS {
    public AmphibiousRobot(int Id, String modelName) {
        super(Id, modelName);
    }

    @Override
    public void performMainTask() {
        System.out.println(getModelName() + " performing main task");
    }

    @Override
    public void fly() {
        System.out.println(getModelName() + " flying");
    }

    @Override
    public void swim() {
        System.out.println(getModelName() + " swimming");
    }

    @Override
    public void getCoordinates() {
        System.out.println(getModelName() + " getting coordinates");

    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Robot[] robots = new Robot[n];
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split(" ");
            String robotType = parts[0];
            int id = Integer.parseInt(parts[1]);
            String modelName = parts[2];
            switch (robotType){
                case "DR":
                    robots[i] = new DroneRobot(id, modelName);
                    break;
                case "FR":
                    robots[i] = new FishRobot(id, modelName);
                    break;
                case "AR":
                    robots[i] = new AmphibiousRobot(id, modelName);
                    break;
            }
        }
        for (int i = 0; i < n; i++){
            Robot robot = robots[i];
            robot.performMainTask();
            if (robot instanceof Flyable){
                ((Flyable) robot).fly();
            }
            if (robot instanceof Swimmable){
                ((Swimmable) robot).swim();
            }
            if (robot instanceof GPS){
                ((GPS) robot).getCoordinates();
            }
            if (i < n-1){
                System.out.println();
            }
        }
        sc.close();
    }
}
