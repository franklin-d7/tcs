package com.devsoftec.jaap.cuenta.cuenta.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.QueryHandler;

@Service
public final class GetCuentaByIdQueryHandler implements QueryHandler<GetCuentaByIdQuery, CuentaResponse> {

    private final CuentaFinderById finder;

    public GetCuentaByIdQueryHandler(CuentaFinderById finder) {
        this.finder = finder;
    }

    @Override
    public CuentaResponse handle(GetCuentaByIdQuery query) {
        return finder.find(query.numeroCuenta());
    }
}
