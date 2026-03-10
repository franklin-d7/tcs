package com.devsoftec.jaap.shared.infrastructure.bus.query;

import org.springframework.context.ApplicationContext;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.*;

@Service
public final class InMemoryQueryBus implements QueryBus {

	private final QueryHandlersInformation information;
	private final ApplicationContext context;

	public InMemoryQueryBus(QueryHandlersInformation information, ApplicationContext context) {
		this.information = information;
		this.context = context;
	}

	@Override
	@SuppressWarnings("unchecked")
	public <R> R ask(Query query) throws QueryHandlerExecutionError {
		try {
			Class<? extends QueryHandler> queryHandlerClass = information.search(query.getClass());

			QueryHandler<Query, Response> handler = (QueryHandler<Query, Response>) context.getBean(queryHandlerClass);

			return (R) handler.handle(query);
		} catch (Throwable error) {
			throw new QueryHandlerExecutionError(error);
		}
	}
}
