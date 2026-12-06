package com.substring.easybuy.common.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.cloud.bus.event.RemoteApplicationEvent;

public class OrderCreatedEvent extends RemoteApplicationEvent {

    private Football football;

    public OrderCreatedEvent() {
        super();
    }

    @JsonCreator
    public OrderCreatedEvent(
            @JsonProperty("source") Object source,
            @JsonProperty("originService") String originService,
            @JsonProperty("destinationService") String destinationService,
            @JsonProperty("football") Football football) {

        super(
                source != null ? source : new Object(),
                originService,
                destinationService
        );

        this.football = football;
    }

    public Football getFootball() {
        return football;
    }

    public void setFootball(Football football) {
        this.football = football;
    }
}

