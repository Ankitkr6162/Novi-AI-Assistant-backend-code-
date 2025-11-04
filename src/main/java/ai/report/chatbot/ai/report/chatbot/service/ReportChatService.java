package ai.report.chatbot.ai.report.chatbot.service;

import ai.report.chatbot.ai.report.chatbot.entity.ReportData;
import ai.report.chatbot.ai.report.chatbot.repository.ReportRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportChatService {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private ChatModel chatModel;

    public String processReportQuery(String userInput) {
        List<ReportData> reports = reportRepository.findByReportNameContainingIgnoreCase(userInput);

        if (reports.isEmpty()) {
            return "No reports found related to: \"" + userInput + "\".";
        }

        StringBuilder xmlContext = new StringBuilder();
        reports.forEach(r -> xmlContext.append("<report name=\"")
                .append(r.getReportName())
                .append("\">")
                .append(r.getReportXml())
                .append("</report>\n"));

        String prompt = """
                You are a data analysis assistant that interprets XML-based reports.
                Use the following XML data to answer the user's question.
                
                User Query:
                %s
                
                XML Data:
                %s
                
                Please summarize or extract relevant details clearly.
                """.formatted(userInput, xmlContext);

        String response = chatModel.call(prompt);
        return (response == null || response.isBlank())
                ? " I couldn't interpret the report data."
                : response.trim();
    }
}

