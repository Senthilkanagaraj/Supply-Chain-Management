package com.supplychain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.supplychain.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	
	
	@Query("select c from Customer c where c.phone= ?1")
	public Customer getCustomerByPhoneNo(long phone);
	
	@Query("select o.customer from Orders o where o.id=?1")
	public Customer getCustomerByOrder(int orderId);
}
