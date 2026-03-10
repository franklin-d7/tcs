package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.QueryHandler;

@Service
public final class GetAllClientesQueryHandler implements QueryHandler<GetAllClientesQuery, ClientesResponse> {

	private final ClienteFinderAll finder;

	public GetAllClientesQueryHandler(ClienteFinderAll finder) {
		this.finder = finder;
	}

	@Override
	public ClientesResponse handle(GetAllClientesQuery query) {
		return finder.find();
	}
}
