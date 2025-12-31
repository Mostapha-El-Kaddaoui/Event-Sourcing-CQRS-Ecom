package org.example.eventsourcingcqrs3.queries.projection;

import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.example.eventsourcingcqrs3.events.ClientCreatedEvent;
import org.example.eventsourcingcqrs3.repository.ClientRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClientEventHandler {
    private final ClientRepository clientRepository;
    @EventHandler
    public void on(ClientCreatedEvent event) {

        Client client = new Client();
        client.setClientId(event.getClientId());
        client.setName(event.getName());
        client.setEmail(event.getEmail());

        clientRepository.save(client);
    }
}
