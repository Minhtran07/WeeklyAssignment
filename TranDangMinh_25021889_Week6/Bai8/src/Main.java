class Report {
    private String title;
    private String content;

    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
interface ReportFormatter {
    String format(Report report);
}
class JsonFormatter implements ReportFormatter {
    @Override
    public String format(Report report) {
        return "{\n" +
                "  \"title\": \"" + report.getTitle() + "\",\n" +
                "  \"content\": \"" + report.getContent() + "\"\n" +
                "}";
    }
}
class XmlFormatter implements ReportFormatter {
    @Override
    public String format(Report report) {
        return "<Report>\n" +
                "  <Title>" + report.getTitle() + "</Title>\n" +
                "  <Content>" + report.getContent() + "</Content>\n" +
                "</Report>";
    }
}
class ReportService{
    private ReportFormatter formatter;
    public ReportService(ReportFormatter formatter){
        this.formatter = formatter;
    }
    public String export(Report data){
        return this.formatter.format(data);
    }
}
public class Main {
    public static void main(String[] args){
        Report myReport = new Report("vibecode", "nen biet ap dung");
        System.out.println("Json");
        ReportFormatter jsonFormatter = new JsonFormatter();
        ReportService reportService =  new ReportService(jsonFormatter);
        System.out.println(reportService.export(myReport));
        System.out.println("xml");
        ReportFormatter xmlFormatter = new XmlFormatter();
        ReportService xmlReportService = new ReportService(xmlFormatter);
        System.out.println(xmlReportService.export(myReport));
    }
}
