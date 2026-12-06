package com.substring.easybuy.products.consumer;

import com.substring.easybuy.products.entity.Football;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQ_Inventory_Message_Listener {

    public static final String INVENTORY_QUEUE="inventory.queue";

        @RabbitListener(queues = INVENTORY_QUEUE)
        public void receiveMessage(Football message) {

            System.out.println("Received in Product Service: " + message.getFootballId()+","+
                    message.getFootballTeamName()+","+message.getNoOfTrophies()+","+message.getFootballRemarks());
        }

}
