package com.jeferson.workshopcassandra.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jeferson.workshopcassandra.dto.ProductDTO;
import com.jeferson.workshopcassandra.services.ProductService;

@RestController
@RequestMapping(value = "/products")
public class ProductController {

	private final ProductService service;
	ProductController(ProductService service){
		this.service = service;
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<ProductDTO> findById(@PathVariable UUID id){
		ProductDTO obj = service.findById(id);
		return ResponseEntity.ok(obj);
	}
	
	@GetMapping
	public ResponseEntity<List<ProductDTO>> findByDepartments(
			@RequestParam(defaultValue = "") String departments){
		List<ProductDTO> list = service.findByDepartments(departments);
		return ResponseEntity.ok(list);
	}
}
