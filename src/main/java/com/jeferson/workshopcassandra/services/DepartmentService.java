package com.jeferson.workshopcassandra.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.jeferson.workshopcassandra.dto.DepartmentDTO;
import com.jeferson.workshopcassandra.model.entities.Department;
import com.jeferson.workshopcassandra.repositories.DepartmentRepository;

@Service
public class DepartmentService {

	private final DepartmentRepository repository;

	DepartmentService(DepartmentRepository repository) {
		this.repository = repository;
	}
	
	public List<DepartmentDTO> findAll(){
		List<Department> list = repository.findAll();
		return list.stream().map(x -> new DepartmentDTO(x)).collect(Collectors.toList());
	}
}
