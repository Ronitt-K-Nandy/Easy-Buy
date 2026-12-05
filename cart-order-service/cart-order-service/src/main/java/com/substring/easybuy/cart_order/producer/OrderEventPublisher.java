package com.substring.easybuy.cart_order.producer;

import com.substring.easybuy.common.events.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventPublisher {

    private final Logger logger = LoggerFactory.getLogger(OrderEventPublisher.class);

    private final KafkaTemplate<String,Object> kafkaTemplate;
    private final String ORDER_TOPIC="order-topic";

    public OrderEventPublisher(KafkaTemplate<String,Object> kafkaTemplate){
        this.kafkaTemplate=kafkaTemplate;
    }

    public void publishOrderCreatedEvent(OrderEvent orderEvent){
        try {
            kafkaTemplate.send(ORDER_TOPIC, orderEvent);
            // kafkaTemplate.send(ORDER_TOPIC, key, orderEvent); -> if you mention key in the overloaded method, it will choose to go into the same partition everytime

            logger.info("Order Event Published Successfully: " + orderEvent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
