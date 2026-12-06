package com.substring.easybuy.inventory.consumer;

import com.substring.easybuy.inventory.domain.Football;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQ_Product_Message_Listener {

    public static final String PRODUCT_QUEUE="product.queue";

        @RabbitListener(queues = PRODUCT_QUEUE)
        public void receiveMessage(Football message) {
            System.out.println("Received in Product Service: " + message.getFootballId()+","+
                    message.getFootballTeamName()+","+message.getNoOfTrophies()+","+message.getFootballRemarks());
        }

}
