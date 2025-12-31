package org.example.eventsourcingcqrs3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("org.example.eventsourcingcqrs3.queries.projection")
public class EventSourcingCqrs3Application {

    public static void main(String[] args) {
        SpringApplication.run(EventSourcingCqrs3Application.class, args);
    }

}
