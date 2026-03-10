package com.devsoftec.jaap.cuenta.cuenta.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.QueryHandler;

@Service
public final class GetAllCuentasQueryHandler implements QueryHandler<GetAllCuentasQuery, CuentasResponse> {

    private final CuentaFinderAll finder;

    public GetAllCuentasQueryHandler(CuentaFinderAll finder) {
        this.finder = finder;
    }

    @Override
    public CuentasResponse handle(GetAllCuentasQuery query) {
        return finder.find();
    }
}
