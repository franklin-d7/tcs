package com.devsoftec.jaap.cuenta.cuenta.application.find;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;

@Service
public final class CuentaFinderById {

    private final CuentaRepository repository;

    public CuentaFinderById(CuentaRepository repository) {
        this.repository = repository;
    }

    public CuentaResponse find(String numeroCuenta) {
        return repository.search(new CuentaId(numeroCuenta))
                .map(CuentaResponse::fromCuenta)
                .orElseThrow(() -> new ResourceNotExist("cuenta", numeroCuenta));
    }
}
