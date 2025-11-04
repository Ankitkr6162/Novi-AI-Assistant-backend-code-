package ai.report.chatbot.ai.report.chatbot.entity;

import jakarta.persistence.*;

@Entity
public class ReportData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String reportName;
    @Lob
    private String reportXml;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getReportXml() {
        return reportXml;
    }

    public void setReportXml(String reportXml) {
        this.reportXml = reportXml;
    }
}
