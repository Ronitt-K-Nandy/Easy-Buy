package com.substring.easybuy.inventory.publisher;

import com.substring.easybuy.inventory.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQ_Inventory_Message_Producer {

        private final RabbitTemplate rabbitTemplate;

        public RabbitMQ_Inventory_Message_Producer(RabbitTemplate rabbitTemplate) {
            this.rabbitTemplate = rabbitTemplate;
        }

        public void sendMessage(Object payload) {
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY,
                    payload
            );
        }
}
