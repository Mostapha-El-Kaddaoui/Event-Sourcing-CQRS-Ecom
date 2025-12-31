package org.example.eventsourcingcqrs3.aggregate;

import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.eventsourcingcqrs3.commands.api.CreateClientCommand;
import org.example.eventsourcingcqrs3.events.ClientCreatedEvent;

@Aggregate
@NoArgsConstructor
public class ClientAggregate {

    @AggregateIdentifier
    private String clientId;
    private String name;
    private String email;

    @CommandHandler
    public ClientAggregate(CreateClientCommand command){
        AggregateLifecycle.apply(new ClientCreatedEvent(
                command.getClientId(),
                command.getName(),
                command.getEmail()
        ));
    }
    @EventSourcingHandler
    public void on(ClientCreatedEvent event){
        this.clientId = event.getClientId();
        this.name = event.getName();
        this.email = event.getEmail();
    }
}
