package com.supplychain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.supplychain.entity.Suppliers;

public interface SuppliersRepository extends JpaRepository<Suppliers,Integer>{
	
	 @Query("select s from Suppliers s where s.id in (select p.supplier.id from Product p where p.id = ?1)")
	    Optional<Suppliers> getSuppliersByProductId(int productId);
}
