package com.spring.ai.demoproject.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class chatController {

    private ChatClient chatClient;

    public chatController(ChatClient.Builder builder){
        this.chatClient = builder.build();

    }

    @GetMapping("/chat")
    public ResponseEntity<String> response(@RequestParam(value="q" ,required=true) String q){
       var modelResponse = chatClient.prompt(q).call().content();
        return ResponseEntity.ok(modelResponse);
    }
}
