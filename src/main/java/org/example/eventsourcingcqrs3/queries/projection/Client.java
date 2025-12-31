package org.example.eventsourcingcqrs3.queries.projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Client {
    @Id
    private String clientId;

    private String name;
    private String email;
}
