
interface Notifier{
    void send(String msg);
}
class EmailNotification implements Notifier{
    @Override
    public void send(String msg) {
        System.out.println("Sending email: " + msg);
    }
}
abstract class NotifierDecorator implements Notifier{
    protected Notifier wrappee;
    public NotifierDecorator(Notifier wrappee){
        this.wrappee = wrappee;
    }

    @Override
    public void send(String msg) {
        wrappee.send(msg);
    }
}
class SMSNotifier extends NotifierDecorator{
    public SMSNotifier(Notifier wrappee){
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("Sending sms: "+msg);
    }
}
class FacebookNotifier extends NotifierDecorator {
    public FacebookNotifier(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("Sending Facebook: " + msg);
    }
}


public class Main {
    public static void main(String[] args){
        System.out.println("Email");
        Notifier n = new EmailNotification();
        n.send("sos");
        System.out.println("Email + SMS");
        n = new SMSNotifier(n);
        n.send("toi van on");
        System.out.println("Email + Sms + facebook");
        n = new FacebookNotifier(n);
        n.send("ok ban");
    }
}
