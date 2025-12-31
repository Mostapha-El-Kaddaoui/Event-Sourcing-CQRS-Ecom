package org.example.eventsourcingcqrs3.commands.api;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class CreateClientCommand {
    @TargetAggregateIdentifier
    private String clientId;
    private String name;
    private String email;
}
