package com.jeferson.workshopcassandra.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.cassandra.repository.AllowFiltering;
import org.springframework.data.cassandra.repository.CassandraRepository;

import com.jeferson.workshopcassandra.model.entities.Product;

public interface ProductRepository extends CassandraRepository<Product, UUID>{

	@AllowFiltering
	List<Product> findByDepartments(String departments);
}
