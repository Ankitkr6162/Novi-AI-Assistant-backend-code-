package ai.report.chatbot.ai.report.chatbot.controller;

import ai.report.chatbot.ai.report.chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:4200")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    public ResponseEntity<String> processUserQuery(@RequestBody Map<String, String> request) {
        String userInput = request.get("message");

        if (userInput == null || userInput.isBlank()) {
            return ResponseEntity.badRequest().body("Please enter a valid question.");
        }

        String response = chatService.routeUserQuery(userInput);
        return ResponseEntity.ok(response);
    }
}

