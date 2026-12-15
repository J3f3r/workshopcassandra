package com.jeferson.workshopcassandra.services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.jeferson.workshopcassandra.dto.ProductDTO;
import com.jeferson.workshopcassandra.model.entities.Product;
import com.jeferson.workshopcassandra.repositories.ProductRepository;
import com.jeferson.workshopcassandra.services.exceptions.ResourceNotFoundException;

@Service
public class ProductService {

	private final ProductRepository repository;

	ProductService(ProductRepository repository) {
		this.repository = repository;
	}

	
	public ProductDTO findById(UUID id) {
		Product entity = getById(id);
		
		return new ProductDTO(entity);
	}
	
	private Product getById(UUID id) {// metodo aux para finfById e update
		Optional<Product> result = repository.findById(id);
		return result.orElseThrow(() -> new ResourceNotFoundException("Id não encontrado"));
	}
	

}
