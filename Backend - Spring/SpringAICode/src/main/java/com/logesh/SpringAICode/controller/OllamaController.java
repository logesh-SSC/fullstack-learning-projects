package com.logesh.SpringAICode.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
public class OllamaController {

    private ChatClient chatClient;

    @Autowired
    @Qualifier("ollamaEmbeddingModel")  
    private EmbeddingModel embeddingModel;

    @Autowired
    private VectorStore vectorStore;

    public OllamaController(OllamaChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

    // public OllamaController(ChatClient.Builder builder) {
    //     this.chatClient = builder
    //                             // .defaultAdvisors(
    //                             //         MessageChatMemoryAdvisor.builder(
    //                             //                 new InMemoryChatMemoryRepository()
    //                             //         ).build()
    //                             // )
    //                             .build();
    // }


    @GetMapping("/api/{prompt}")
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

    @GetMapping("/api/recommend")
    public String getRecommendString(@RequestParam String year,@RequestParam String lang, @RequestParam String genere) {

        String tempt = """
                    suggest only one good movie in {lang} on {year} in {genere} genere
                """;
        
        PromptTemplate promptTemplate = new PromptTemplate(tempt);
        Prompt prompt = promptTemplate.create(Map.of("year",year,"lang",lang,"genere",genere));

        String response = chatClient
                            .prompt(prompt)
                            .call()
                            .content();

        return response;
    }

    /*@PostMapping("/api/embbed")
    public float[] getEmbbed(@RequestParam String text) {
        return embeddingModel.embed(text);
    }

    @PostMapping("/api/similarity")
    public double getSimilarity(@RequestParam String text1, @RequestParam String text2) {
        float[] embedding1 = embeddingModel.embed(text1);
        float[] embedding2 = embeddingModel.embed(text2);

        double dotProduct = 0;
        double norm1 = 0;
        double norm2 = 0;

        for (int i = 0; i < embedding1.length; i++) {
            dotProduct += embedding1[i] * embedding2[i];
            norm1 += Math.pow(embedding1[i], 2);
            norm2 += Math.pow(embedding2[i], 2);
        }

        return dotProduct*100 / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    
    @PostMapping("/api/product")
    public List<Document> getProducts(@RequestParam String text) {
        //  return vectorStore.similaritySearch(text);
        return vectorStore.similaritySearch(SearchRequest.builder().query(text).topK(2).build());
    }*/

    @PostMapping("/api/ask")
    public String getAnswerUsingRag(@RequestParam String query) {
        return chatClient
                    .prompt(query)
                    .advisors(
                            QuestionAnswerAdvisor.builder(vectorStore).build()
                        )
                    .call()
                    .content();
    }
}
