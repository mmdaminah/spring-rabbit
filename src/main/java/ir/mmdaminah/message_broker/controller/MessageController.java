package ir.mmdaminah.message_broker.controller;

import ir.mmdaminah.message_broker.dto.SendMessageRequest;
import ir.mmdaminah.message_broker.publisher.RabbitMQProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MessageController {

    private final RabbitMQProducer rabbitMQProducer;

    @PostMapping("/publish")
    public ResponseEntity<String> sendMessage(
            @RequestBody SendMessageRequest message
    ) {
        rabbitMQProducer.send(message.message());
        return ResponseEntity.ok("Message sent to RabbitMQ...");
    }

}