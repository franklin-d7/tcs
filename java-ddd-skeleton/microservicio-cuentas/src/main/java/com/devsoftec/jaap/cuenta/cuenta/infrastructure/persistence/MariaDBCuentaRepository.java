package com.devsoftec.jaap.cuenta.cuenta.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.criteria.*;
import com.devsoftec.jaap.shared.infrastructure.persistence.hibernate.HibernateRepository;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;

@Transactional
@Service
public class MariaDBCuentaRepository extends HibernateRepository<Cuenta> implements CuentaRepository {

	public MariaDBCuentaRepository(SessionFactory sessionFactory) {
		super(sessionFactory, Cuenta.class);
	}

	@Override
	public void save(Cuenta cuenta) {
		merge(cuenta);
	}

	@Override
	public Optional<Cuenta> search(CuentaId id) {
		return byIdString(id.value());
	}

	@Override
	public List<Cuenta> findAll() {
		return all();
	}

	@Override
	public void delete(CuentaId id) {
		search(id).ifPresent(cuenta -> sessionFactory.getCurrentSession().remove(
				sessionFactory.getCurrentSession().contains(cuenta)
						? cuenta
						: sessionFactory.getCurrentSession().merge(cuenta)));
	}

	@Override
	public boolean uniqueField(String fieldName, String value) {
		Filter filter = new Filter(new FilterField(fieldName), FilterOperator.EQUAL, new FilterValue(value));
		Filters filters = new Filters(List.of(filter));
		Criteria criteria = new Criteria(filters, new Order(null, OrderType.NONE), Optional.empty(), Optional.empty());
		return byCriteria(criteria).isEmpty();
	}
}
