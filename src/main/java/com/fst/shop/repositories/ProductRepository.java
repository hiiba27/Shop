package com.fst.shop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fst.shop.entities.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
