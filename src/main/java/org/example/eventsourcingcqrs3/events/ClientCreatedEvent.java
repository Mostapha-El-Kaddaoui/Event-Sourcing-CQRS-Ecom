package org.example.eventsourcingcqrs3.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ClientCreatedEvent {
    private String clientId;
    private String name;
    private String email;
}
