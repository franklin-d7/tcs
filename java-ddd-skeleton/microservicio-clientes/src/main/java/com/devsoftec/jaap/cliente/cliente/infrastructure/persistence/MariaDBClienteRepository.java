package com.devsoftec.jaap.cliente.cliente.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.criteria.*;
import com.devsoftec.jaap.shared.infrastructure.persistence.hibernate.HibernateRepository;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;

@Transactional
@Service
public class MariaDBClienteRepository extends HibernateRepository<Cliente> implements ClienteRepository {

	public MariaDBClienteRepository(SessionFactory sessionFactory) {
		super(sessionFactory, Cliente.class);
	}

	@Override
	public void save(Cliente cliente) {
		merge(cliente);
	}

	@Override
	public Optional<Cliente> search(ClienteId id) {
		return byId(id);
	}

	@Override
	public List<Cliente> findAll() {
		return all();
	}

	@Override
	public void delete(ClienteId id) {
		search(id).ifPresent(cliente -> sessionFactory.getCurrentSession().remove(
				sessionFactory.getCurrentSession().contains(cliente)
						? cliente
						: sessionFactory.getCurrentSession().merge(cliente)));
	}

	@Override
	public boolean uniqueField(String fieldName, String value) {
		Filter filter = new Filter(new FilterField(fieldName), FilterOperator.EQUAL, new FilterValue(value));
		Filters filters = new Filters(List.of(filter));

		Criteria criteria = new Criteria(filters, new Order(null, OrderType.NONE), Optional.empty(), Optional.empty());
		List<Cliente> account = byCriteria(criteria);
		return account.isEmpty();
	}
}
