package com.App.AutoDev;

import org.springframework.stereotype.Service;

@Service
public class ChatService {
 
    public String generateReply(String message) {
        // Simple mock reply logic
        if (message.toLowerCase().contains("hello")) {
            return " Hi there! How can I help you?";
        } else if (message.toLowerCase().contains("price")) {
            return " Our prices are available on the pricing page.";
        } else if (message.toLowerCase().contains("bye")) {
            return " Goodbye! Have a great day!";
        }
        return " I received: " + message;
    }
}