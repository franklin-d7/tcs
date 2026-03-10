package com.devsoftec.jaap.cuenta.cuenta.application.update;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;

@Service
public final class CuentaUpdater {

    private final CuentaRepository repository;

    public CuentaUpdater(CuentaRepository repository) {
        this.repository = repository;
    }

    public void update(String numeroCuenta, String tipoCuenta, BigDecimal saldoInicial,
            Boolean estado, String clienteId) {
        Cuenta cuenta = repository.search(new CuentaId(numeroCuenta))
                .orElseThrow(() -> new ResourceNotExist("cuenta", numeroCuenta));
        cuenta.update(tipoCuenta, saldoInicial, estado, clienteId);
        repository.save(cuenta);
    }
}
