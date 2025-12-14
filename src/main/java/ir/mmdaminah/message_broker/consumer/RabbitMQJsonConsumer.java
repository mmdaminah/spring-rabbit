package ir.mmdaminah.message_broker.consumer;

import ir.mmdaminah.message_broker.dto.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RabbitMQJsonConsumer {


    @RabbitListener(queues = {"${rabbitmq.json.name}"})
    public void consume(User user) {
        log.info("message: {}", user);
    }
}
