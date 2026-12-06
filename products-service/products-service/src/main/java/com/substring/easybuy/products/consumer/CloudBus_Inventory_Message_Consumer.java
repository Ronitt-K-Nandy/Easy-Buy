package com.substring.easybuy.products.consumer;

import com.substring.easybuy.common.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CloudBus_Inventory_Message_Consumer {
    @EventListener
    public void handleOrderCreated(OrderCreatedEvent event) {
        System.out.println("Received remote order event: " + event.getFootball().getFootballId()+"\n"+
                event.getFootball().getFootballTeamName()+"\n"+event.getFootball().getNoOfTrophies()+"\n"+
                event.getFootball().getFootballRemarks());
    }
}

