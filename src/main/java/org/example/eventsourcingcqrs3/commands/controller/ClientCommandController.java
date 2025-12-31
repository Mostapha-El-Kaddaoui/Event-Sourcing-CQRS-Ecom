package org.example.eventsourcingcqrs3.commands.controller;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.example.eventsourcingcqrs3.commands.api.CreateClientCommand;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/commands/clients")
@RequiredArgsConstructor
public class ClientCommandController {
    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public String createClient(@RequestBody CreateClientRequest request) {

        String clientId = UUID.randomUUID().toString();

        commandGateway.send(
                new CreateClientCommand(
                        clientId,
                        request.name(),
                        request.email()
                )
        );

        return clientId;
    }
}
record CreateClientRequest(String name, String email) {}
