package org.example.eventsourcingcqrs3.queries.handler;

import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.example.eventsourcingcqrs3.queries.api.GetAllClientsQuery;
import org.example.eventsourcingcqrs3.queries.projection.Client;
import org.example.eventsourcingcqrs3.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
@RequiredArgsConstructor
public class ClientQueryHandler {
    private final ClientRepository clientRepository;

    @QueryHandler
    public List<Client> handle(GetAllClientsQuery query) {
        return clientRepository.findAll();
    }
}
