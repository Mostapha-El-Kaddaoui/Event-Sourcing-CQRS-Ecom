package org.example.eventsourcingcqrs3.repository;

import org.example.eventsourcingcqrs3.queries.projection.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, String> {
}
