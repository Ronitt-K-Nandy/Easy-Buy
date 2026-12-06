package com.substring.easybuy.inventory.web;

import com.substring.easybuy.common.events.Football;
import com.substring.easybuy.inventory.publisher.CloudBus_Inventory_Message_Producer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequestMapping("/inventories/cloudBus")
public class CloudBusController {

	private CloudBus_Inventory_Message_Producer cloudBusInventoryMessageProducer;

	public CloudBusController(CloudBus_Inventory_Message_Producer cloudBusInventoryMessageProducer) {
		this.cloudBusInventoryMessageProducer = cloudBusInventoryMessageProducer;
	}

	@GetMapping
	public void sendMessageThroughRabbitMQ(){
		Football football = new Football(
				2,
				"Madrid",
				10,
				"Is it correct?"
		);
		cloudBusInventoryMessageProducer.notifyInventoryService(football);
	}

}
