package ir.mmdaminah.message_broker.controller;

import ir.mmdaminah.message_broker.dto.User;
import ir.mmdaminah.message_broker.publisher.RabbitMqJsonProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MessageJsonController {

    private final RabbitMqJsonProducer rabbitMqJsonProducer;

    @PostMapping("/publish-json")
    public ResponseEntity<String> sendJsonMessage(@RequestBody User user) {
        rabbitMqJsonProducer.send(user);
        return ResponseEntity.ok("Json message sent to RabbitMQ...");
    }

}
