package com.fst.shop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fst.shop.entities.Category;

public interface CategoryRepository extends JpaRepository<Category,Long>{

}
