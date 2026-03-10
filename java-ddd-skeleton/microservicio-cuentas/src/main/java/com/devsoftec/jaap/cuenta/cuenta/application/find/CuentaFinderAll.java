package com.devsoftec.jaap.cuenta.cuenta.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;

@Service
public final class CuentaFinderAll {

    private final CuentaRepository repository;

    public CuentaFinderAll(CuentaRepository repository) {
        this.repository = repository;
    }

    public CuentasResponse find() {
        return CuentasResponse.fromList(repository.findAll());
    }
}
