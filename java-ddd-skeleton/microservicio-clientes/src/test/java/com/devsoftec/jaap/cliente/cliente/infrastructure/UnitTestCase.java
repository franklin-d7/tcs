package com.devsoftec.jaap.cliente.cliente.infrastructure;

import static org.mockito.Mockito.*;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;

import com.devsoftec.jaap.shared.domain.bus.event.DomainEvent;
import com.devsoftec.jaap.shared.domain.bus.event.EventBus;
import com.devsoftec.jaap.shared.domain.bus.query.Query;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.domain.bus.query.Response;

/**
 * Caso base para pruebas unitarias del microservicio de clientes.
 * Provee mocks de EventBus y QueryBus, y utilidades de verificación.
 */
public abstract class UnitTestCase {

    protected EventBus eventBus;
    protected QueryBus queryBus;

    @BeforeEach
    protected void setUp() {
        eventBus = mock(EventBus.class);
        queryBus = mock(QueryBus.class);
    }

    public void shouldHavePublished(List<DomainEvent> domainEvents) {
        verify(eventBus, atLeastOnce()).publish(domainEvents);
    }

    public void shouldHavePublished(DomainEvent domainEvent) {
        shouldHavePublished(Collections.singletonList(domainEvent));
    }

    public void shouldAsk(Query query, Response response) {
        when(queryBus.ask(query)).thenReturn(response);
    }
}
