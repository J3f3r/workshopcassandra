package com.jeferson.workshopcassandra.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeferson.workshopcassandra.dto.DepartmentDTO;
import com.jeferson.workshopcassandra.services.DepartmentService;

@RestController
@RequestMapping(value = "/departments")
public class DepatmentController {

	private final DepartmentService service;
	DepatmentController(DepartmentService service){
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<DepartmentDTO>> findAll(){
		List<DepartmentDTO> list = service.findAll();
		return ResponseEntity.ok(list);
	}
}
