package story.campaign;

public class Report {
    private String reportId;
    private String content;
    private double reliability;
    public boolean isReliable() {
        return reliability >= 0.8;
    }

    public Report(String id, String content, double reliability) {
        reportId = id;
        this.content = content;
        this.reliability = reliability;
    }

    public String toString() {
        return reportId + "｜" + content;
    }
}
