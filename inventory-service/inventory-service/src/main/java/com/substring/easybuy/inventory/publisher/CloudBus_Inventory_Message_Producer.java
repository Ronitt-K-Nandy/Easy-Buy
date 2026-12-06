package com.substring.easybuy.inventory.publisher;

import com.substring.easybuy.common.events.Football;
import com.substring.easybuy.common.events.OrderCreatedEvent;
import org.springframework.cloud.bus.BusProperties;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class CloudBus_Inventory_Message_Producer {

        private final ApplicationEventPublisher publisher;
        private final BusProperties busProperties;

        public CloudBus_Inventory_Message_Producer(ApplicationEventPublisher publisher, BusProperties busProperties) {
            this.publisher = publisher;
            this.busProperties = busProperties;
        }

        public void notifyInventoryService(Football football) {
            System.out.println("Publishing order event : " + football);

            // Sends ONLY to instances whose bus ID starts with "inventory-service:" -> then , "inventory-service:**"
            OrderCreatedEvent event = new OrderCreatedEvent(
                    this,
                    busProperties.getId(),
                    "**",
                    football
            );
            publisher.publishEvent(event);
            System.out.println("Published successfully");
        }

}
