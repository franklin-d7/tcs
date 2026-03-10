package com.devsoftec.jaap.cuenta.movimiento.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.infrastructure.persistence.hibernate.HibernateRepository;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoRepository;

@Transactional
@Service
public class MariaDBMovimientoRepository extends HibernateRepository<Movimiento>
        implements MovimientoRepository {

    public MariaDBMovimientoRepository(SessionFactory sessionFactory) {
        super(sessionFactory, Movimiento.class);
    }

    @Override
    public void save(Movimiento movimiento) {
        persist(movimiento);
    }

    @Override
    public List<Movimiento> findAll() {
        return all();
    }

    @Override
    public List<Movimiento> findByCuentasAndDateRange(List<String> numeroCuentas,
            LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        if (numeroCuentas == null || numeroCuentas.isEmpty()) {
            return List.of();
        }
        String hql = "FROM Movimiento m WHERE m.numeroCuenta IN :numeroCuentas "
                + "AND m.fecha BETWEEN :fechaInicio AND :fechaFin ORDER BY m.fecha";
        return sessionFactory.getCurrentSession()
                .createQuery(hql, Movimiento.class)
                .setParameter("numeroCuentas", numeroCuentas)
                .setParameter("fechaInicio", fechaInicio)
                .setParameter("fechaFin", fechaFin)
                .getResultList();
    }

    @Override
    public boolean uniqueField(String fieldName, String value) {
        return true;
    }
}
