package com.substring.easybuy.inventory.web;

import com.substring.easybuy.inventory.domain.Football;
import com.substring.easybuy.inventory.publisher.RabbitMQ_Inventory_Message_Producer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@Slf4j
@RequestMapping("/inventories/rabbitmq")
public class RabbitMQController {

	private final RabbitMQ_Inventory_Message_Producer rabbitMQInventoryProducer;

	public RabbitMQController(RabbitMQ_Inventory_Message_Producer rabbitMQInventoryProducer) {
		this.rabbitMQInventoryProducer = rabbitMQInventoryProducer;
	}

	@GetMapping
	public void sendMessageThroughRabbitMQ(){
		Football football = new Football();
		football.setFootballId(2);
		football.setFootballTeamName("Madrid");
		football.setNoOfTrophies(0);
		football.setFootballRemarks("Work is done!");

		rabbitMQInventoryProducer.sendMessage(football);
	}

}
