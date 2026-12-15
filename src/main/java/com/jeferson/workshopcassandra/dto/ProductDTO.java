package com.jeferson.workshopcassandra.dto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.jeferson.workshopcassandra.model.embedded.Prop;
import com.jeferson.workshopcassandra.model.entities.Product;

public class ProductDTO {

	private UUID id;
	private String departments;// agregado
	private Double price;
	private Instant moment;
	private String name;
	private String description;
	
	private List<Prop> props = new ArrayList<>();
	
	public ProductDTO() {}

	public ProductDTO(UUID id, String departments, Double price, Instant moment, String name, String description) {
		super();
		this.id = id;
		this.departments = departments;
		this.price = price;
		this.moment = moment;
		this.name = name;
		this.description = description;
	}
	
	public ProductDTO(Product entity) {
		super();
		id = entity.getId();
		departments = entity.getDepartments();
		price = entity.getPrice();
		moment = entity.getMoment();
		name = entity.getName();
		description = entity.getDescription();
		
		props.addAll(entity.getProps());
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getDepartments() {
		return departments;
	}

	public void setDepartments(String departments) {
		this.departments = departments;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Instant getMoment() {
		return moment;
	}

	public void setMoment(Instant moment) {
		this.moment = moment;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Prop> getProps() {
		return props;
	}
	
}
