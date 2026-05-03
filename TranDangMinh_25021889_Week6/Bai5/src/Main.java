class Logger{
    private static Logger instance;
    private Logger(){}
    public static Logger getInstance(){
        if (instance == null){
            instance = new Logger();
        }
        return instance;
    }
    public void log(String message) {
        System.out.println("[LOGGER] " + message);
    }
}

interface Export{
    void exportData();
}

class PdfExport implements Export{
    @Override
    public void exportData() {
        System.out.println("xuat file pdf");
    }
}
class ExcelExport implements Export{
    @Override
    public void exportData() {
        System.out.println("Xuat file excel");
    }
}

interface ExportFactory{
     Export createExport();
}
class PdfFactory implements ExportFactory{
    @Override
    public Export createExport() {
        return new PdfExport();
    }
}
class ExcelFactory implements ExportFactory{
    @Override
    public Export createExport() {
        return new ExcelExport();
    }
}


class OldPlayer{
    void playFile(String name){
        System.out.println("old player dang phat file: "+ name);
    }
}
interface Player{
    void play(String name);
}
class PlayerAdapter implements Player{
    private OldPlayer oldPlayer;
    public PlayerAdapter(OldPlayer oldPlayer){
        this.oldPlayer = oldPlayer;
    }

    @Override
    public void play(String name) {
        oldPlayer.playFile(name);
    }
}

class Configuration implements Cloneable{
    private String theme;
    private int volume;
    public Configuration(String theme, int volume){
        this.theme = theme;
        this.volume = volume;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }
    public void showConfig() {
        System.out.println("Configuration [Theme=" + theme + ", Volume=" + volume + "]");
    }
    @Override
    public Configuration clone() {
        try {
            return (Configuration) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
public class Main {
    public static void main(String[] args){
        System.out.println("Singleton test");
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        System.out.println("logger 1 logger 2 same address: " + (logger2 == logger1));
        System.out.println("Factory method test");
        ExportFactory factory = new PdfFactory();
        Export pdf = factory.createExport();
        pdf.exportData();
        ExportFactory excelfactory = new ExcelFactory();
        Export excel = excelfactory.createExport();
        excel.exportData();



        System.out.println("Adapter test");
        OldPlayer oldPlayer = new OldPlayer();
        Player player = new PlayerAdapter(oldPlayer);
        player.play("sontungmtp");
        System.out.println("prototype test");
        Configuration originConfig = new Configuration("Dark", 100);
        System.out.println("origin: " );
        originConfig.showConfig();
        Configuration clonedConfig = originConfig.clone();
        clonedConfig.setTheme("light");
        clonedConfig.setVolume(50);
        System.out.println("after: ");
        clonedConfig.showConfig();
        System.out.println("origin remains unchanged");
        originConfig.showConfig();
    }
}
