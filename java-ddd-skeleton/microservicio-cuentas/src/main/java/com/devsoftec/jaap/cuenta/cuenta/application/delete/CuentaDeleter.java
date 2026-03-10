package com.devsoftec.jaap.cuenta.cuenta.application.delete;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;

@Service
public final class CuentaDeleter {

    private final CuentaRepository repository;

    public CuentaDeleter(CuentaRepository repository) {
        this.repository = repository;
    }

    public void delete(String numeroCuenta) {
        repository.search(new CuentaId(numeroCuenta))
                .orElseThrow(() -> new ResourceNotExist("cuenta", numeroCuenta));
        repository.delete(new CuentaId(numeroCuenta));
    }
}
