package ir.mmdaminah.message_broker.publisher;

import ir.mmdaminah.message_broker.dto.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RabbitMqJsonProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routingJsonKey}")
    private String routingKey;

    private final RabbitTemplate rabbitTemplate;

    public void send(User user) {
        log.info("Sending user: {}", user);
        rabbitTemplate.convertAndSend(exchangeName, routingKey, user);
    }

}
