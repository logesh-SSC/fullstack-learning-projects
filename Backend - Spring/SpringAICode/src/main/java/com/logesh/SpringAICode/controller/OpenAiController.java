package com.logesh.SpringAICode.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;


// @RestController
public class OpenAiController {

    private ChatClient chatClient;

    // public OpenAiController(OpenAiChatModel chatModel) {
    //     this.chatClient = ChatClient.create(chatModel);
    // }

    public OpenAiController(ChatClient.Builder builder) {
        this.chatClient = builder
                                // .defaultAdvisors(
                                //         MessageChatMemoryAdvisor.builder(
                                //                 new InMemoryChatMemoryRepository()
                                //         ).build()
                                // )
                                .build();
    }


    // @GetMapping("/api/{prompt}")
    public ResponseEntity<String> getResponse(@PathVariable String prompt) {
        
        // String response = chatClient
        //                     .prompt(prompt)
        //                     .call()
        //                     .content();

        ChatResponse chatResponse =   chatClient
                                    .prompt(prompt)
                                    .call()
                                    .chatResponse(); 
                                    
        System.out.println("model: " + chatResponse.getMetadata().getModel());

        String response = chatResponse
                                .getResult()
                                .getOutput()
                                .getText();

        return ResponseEntity.ok(response);
    }
}
