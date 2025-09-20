package com.supplychain.DAO;

import java.util.List;
import java.util.Optional;

import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.supplychain.entity.Suppliers;
import com.supplychain.repository.SuppliersRepository;

@Repository
public class SuppliersDao {
	
	@Autowired
	private SuppliersRepository suppliersRepository;
	
	public Suppliers saveSupplier(Suppliers suppliers)
	{
		return suppliersRepository.save(suppliers);
	}
	public List<Suppliers> getAllSuppliers(){
		return suppliersRepository.findAll();
	}
	public Optional<Suppliers> getSuppliersById(Integer id)
	{
		return suppliersRepository.findById(id);
	}
	public Suppliers updateSuppliers(Suppliers suppliers)
	{
		return suppliersRepository.save(suppliers);
	}
	public void deleteSuppliers(Suppliers suppliers)
	{
		suppliersRepository.delete(suppliers);
		return;
	}
	  public Optional<Suppliers> getSupplierByProductId(int productId) {
	        return suppliersRepository.getSuppliersByProductId(productId);
	    }
	public org.springframework.data.domain.Page<Suppliers> getSuppliersByPageAndSort(int pageNo,int pageSize,String field)
	{
		return suppliersRepository.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
}
