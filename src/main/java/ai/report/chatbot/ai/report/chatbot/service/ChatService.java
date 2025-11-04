package ai.report.chatbot.ai.report.chatbot.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private EmployeeChatService employeeChatService;

    @Autowired
    private ReportChatService reportChatService;

    @Autowired
    private ChatModel chatModel; // Ollama model for fallback

    public String routeUserQuery(String userInput) {
        String lowerInput = userInput.toLowerCase();

        if (lowerInput.contains("employee")) {
            return employeeChatService.processEmployeeQuery(userInput);
        } else if (lowerInput.contains("report")) {
            return reportChatService.processReportQuery(userInput);
        } else {
            return defaultChatResponse(userInput);
        }
    }

    // Optional fallback for general messages
    public String defaultChatResponse(String userInput) {
        String prompt = """
            You are a helpful AI assistant. 
            Respond to the user message conversationally.

            User Message:
            %s
            """.formatted(userInput);

        String response = chatModel.call(prompt);
        return (response == null || response.isBlank())
                ? "I didn’t quite understand. Could you rephrase that?"
                : response.trim();
    }
}

