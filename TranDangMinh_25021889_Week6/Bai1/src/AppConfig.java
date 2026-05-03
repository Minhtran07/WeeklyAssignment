public class AppConfig {
    private static AppConfig instance;
    private String appName = "App";
    private String version = "4.0";
    private String logLevel = "INFO";
    private AppConfig(){}
    public static synchronized AppConfig getInstance(){
        if (instance == null){
            instance = new AppConfig();
        }
        return instance;
    }
}

class Main{
    public static void main(String[] args){
        new Thread(() -> {
            AppConfig config1 = AppConfig.getInstance();
            System.out.println("Luồng 1 - HashCode: " + config1.hashCode());
        }).start();
        new Thread(() -> {
            AppConfig config2 = AppConfig.getInstance();
            System.out.println("Luồng 2 - HashCode: " + config2.hashCode());
        }).start();
    }
}
