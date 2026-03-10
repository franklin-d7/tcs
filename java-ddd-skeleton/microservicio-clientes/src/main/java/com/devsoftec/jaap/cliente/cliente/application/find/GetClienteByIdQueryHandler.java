package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.QueryHandler;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;

@Service
public final class GetClienteByIdQueryHandler implements QueryHandler<GetClienteByIdQuery, ClienteResponse> {

	private final ClienteFinderById finder;

	public GetClienteByIdQueryHandler(ClienteFinderById finder) {
		this.finder = finder;
	}

	@Override
	public ClienteResponse handle(GetClienteByIdQuery query) {
		return finder.find(new ClienteId(query.id()));
	}
}
