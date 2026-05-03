public class Logger {
    private static Logger instance;
    private Logger(){}
    public static Logger getInstance(){
        if(instance == null){
            instance = new Logger();
        }
        return instance;
    }
    public void logInfo(String msg){
        System.out.println("[INFO] " + msg);
    }
    public void logError(String msg){
        System.out.println("[ERROR] " + msg);
    }
}
class Main{
    public static void main(String[] args){
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        System.out.println("Logger instances equal:" + (logger2 == logger1));
        logger1.logInfo("Application started");
        logger1.logInfo("Processing data...");
        logger2.logError("Something went wrong");
    }
}