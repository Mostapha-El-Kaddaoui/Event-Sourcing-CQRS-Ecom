package org.example.eventsourcingcqrs3.queries.controller;


import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.example.eventsourcingcqrs3.queries.api.GetAllClientsQuery;
import org.example.eventsourcingcqrs3.queries.projection.Client;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.axonframework.messaging.responsetypes.ResponseTypes;

import java.util.List;

@RestController
@RequestMapping("/query/client")
@RequiredArgsConstructor
public class ClientQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public List<Client> getAllClients() {
        return queryGateway.query(
                new GetAllClientsQuery(),
                ResponseTypes.multipleInstancesOf(Client.class)
        ).join();
    }
}
