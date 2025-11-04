package ai.report.chatbot.ai.report.chatbot.service;

import ai.report.chatbot.ai.report.chatbot.entity.EmployeeDetails;
import ai.report.chatbot.ai.report.chatbot.repository.EmployeeDetailsRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class EmployeeChatService {

    @Autowired
    private EmployeeDetailsRepository employeeRepository;

    @Autowired
    private ChatModel chatModel;

    public String processEmployeeQuery(String userInput) {
        Pattern pattern = Pattern.compile("(?i)employee\\s+(\\w+)");
        Matcher matcher = pattern.matcher(userInput);
        if (!matcher.find()) {
            return "Please specify an employee name, e.g., 'Tell me about employee John'.";
        }

        String username = matcher.group(1);
        Optional<EmployeeDetails> empOpt = employeeRepository.findByUsernameIgnoreCase(username);

        if (empOpt.isEmpty()) {
            return "No employee found with username: " + username;
        }

        EmployeeDetails emp = empOpt.get();

        String context = """
            Employee Details:
            ID: %d
            Username: %s
            Email: %s
            Created At: %s
            Updated At: %s
            """.formatted(emp.getId(), emp.getUsername(), emp.getEmail(), emp.getCreatedAt(), emp.getUpdatedAt());

        String prompt = """
            You are an HR assistant chatbot.
            Based on the following employee record, summarize the details clearly.

            User Query: %s

            Database Record:
            %s
            """.formatted(userInput, context);

        String response = chatModel.call(prompt);
        return (response == null || response.isBlank())
                ? "Unable to retrieve employee details. Try again later."
                : response.trim();
    }
}

