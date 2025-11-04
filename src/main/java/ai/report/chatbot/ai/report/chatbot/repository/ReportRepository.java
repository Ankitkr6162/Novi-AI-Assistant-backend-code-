package ai.report.chatbot.ai.report.chatbot.repository;

import ai.report.chatbot.ai.report.chatbot.entity.ReportData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<ReportData, Long> {

    List<ReportData> findByReportNameContainingIgnoreCase(String reportName);

}
