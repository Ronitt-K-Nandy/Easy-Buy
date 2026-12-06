package com.substring.easybuy.products.controller;

import com.substring.easybuy.products.entity.Football;
import com.substring.easybuy.products.publisher.RabbitMQ_Product_Message_Producer;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequestMapping("/products/rabbitmq")
public class RabbitMQController {


        private final RabbitMQ_Product_Message_Producer rabbitMQProductProducer;

        public RabbitMQController(RabbitMQ_Product_Message_Producer rabbitMQProductProducer) {
            this.rabbitMQProductProducer = rabbitMQProductProducer;
        }

        @GetMapping
        public void sendMessageThroughRabbitMQ(){
            Football football = new Football();
            football.setFootballId(1);
            football.setFootballTeamName("Real Madrid");
            football.setNoOfTrophies(106);
            football.setFootballRemarks("Mistakes have been corrected, Please check once.Real Madrid is always at Number 1.");
            rabbitMQProductProducer.sendMessage(football);
        }


}
