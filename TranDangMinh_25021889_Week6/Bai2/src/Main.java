interface Notification{
    void send(String msg);
}
class EmailNotification implements Notification{
    @Override
    public void send(String msg) {
        System.out.println("Sending through email: " + msg);
    }
}
class SmsNotification implements Notification{
    @Override
    public void send(String msg) {
        System.out.println("Sending through Sms: " + msg);
    }
}
abstract class NotificationApp{
    protected abstract Notification createNotification();
    public void notifyUser(String msg){
        Notification notification = createNotification();
        notification.send(msg);

    }
}
class EmailApp extends NotificationApp{
    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
class SmsApp extends NotificationApp{
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
public class Main {
    public static void main(String[] args){
        System.out.println("Email test");
        NotificationApp emailApp = new EmailApp();
        emailApp.notifyUser("CoXuyVibeCode");
        System.out.println();
        System.out.println("Sms test");
        NotificationApp smsApp = new SmsApp();
        smsApp.notifyUser("TuChoiVibeCode");

    }
}
