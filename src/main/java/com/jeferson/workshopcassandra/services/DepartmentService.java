package com.jeferson.workshopcassandra.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.jeferson.workshopcassandra.dto.DepartmentDTO;
import com.jeferson.workshopcassandra.model.entities.Department;
import com.jeferson.workshopcassandra.repositories.DepartmentRepository;
import com.jeferson.workshopcassandra.services.exceptions.ResourceNotFoundException;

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
	
	public DepartmentDTO findById(UUID id) {
		Optional<Department> result = repository.findById(id);
		Department entity = result.orElseThrow(() -> new ResourceNotFoundException("Id não encontrado"));
		return new DepartmentDTO(entity);
	}
	
	public DepartmentDTO insert (DepartmentDTO dto) {
		Department entity = new Department();
		entity.setId(UUID.randomUUID());// pois nao eh autoincremental
		copyDtoToEntity(entity, dto);
		entity = repository.save(entity);
		return new DepartmentDTO(entity);
	}

	private void copyDtoToEntity(Department entity, DepartmentDTO dto) {// metodo aux reutilizavel
		entity.setName(dto.getName());
	}
}
