package com.fst.shop.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Product {
	@Id
	@GeneratedValue
	private long id;
	
	private String name;
	
	private double price;
	
	private String description;
	
	
	
	
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	} 
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Product() {}
	public Product( String name, double price, String description , Category category) {
		super();
		this.name = name;
		this.price = price;
		this.description = description;
	}
	  @ManyToOne
	  @JoinColumn(name="id_Category")
	    private Category category;

	    @ManyToOne
	    private Supplier supplier;
	    
	    public Category getCategory() {
	        return category;
	    }

	    public void setCategory(Category category) {
	        this.category = category;
	    }

	    public Supplier getSupplier() {
	        return supplier;
	    }

	    public void setSupplier(Supplier supplier) {
	        this.supplier = supplier;
	    }
}
