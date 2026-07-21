//package kz.flowai.controller;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/chat")
//public class ChatApiController {
//
//    private final ChatClient chatClient;
//
//    @Autowired
//    public ChatApiController(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder
//                .defaultSystem("Ты профессиональный ИИ-ассистент компании FlowTech. Твоя задача — консультировать клиентов по вопросам интеграции искусственного интеллекта в бизнес, автоматизации процессов и разработки ПО. Отвечай вежливо, лаконично и от лица человека.")
//                .build();
//    }
//
//    @PostMapping("/send")
//    public ResponseEntity<String> sendMessage(@RequestParam String message) {
//        if (message == null || message.trim().isEmpty()) {
//            return ResponseEntity.badRequest().body("Сообщение не может быть пустым");
//        }
//
//        try {
//            String aiResponse = chatClient.prompt()
//                    .user(message)
//                    .call()
//                    .content();
//            return ResponseEntity.ok(aiResponse);
//        } catch (Exception e) {
//            return ResponseEntity.internalServerError().body("Не удалось получить ответ от ИИ-помощника");
//        }
//    }
//}