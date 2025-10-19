package com.App.AutoDev;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*") // Allow GitHub Pages or any frontend domain
public class ChatController {
 
    @Autowired
    private ChatService chatService;
 
    @PostMapping
    public ChatMessage chat(@RequestBody ChatMessage request) {
        String userMessage = request.getMessage();
        String reply = chatService.generateReply(userMessage);
        return new ChatMessage(userMessage, reply);
    }
 
    @GetMapping("/ping")
    public String ping() {
        return "Chat backend is running ✅";
    }
}
 