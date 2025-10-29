package com.fst.shop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;


import com.fst.shop.entities.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier,Long> {

}
