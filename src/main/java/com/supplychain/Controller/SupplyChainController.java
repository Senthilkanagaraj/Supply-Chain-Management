package com.supplychain.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supplychain.DAO.SuppliersDao;
import com.supplychain.DTO.ResponseStructure;
import com.supplychain.entity.Suppliers;
import com.supplychain.repository.SuppliersRepository;
import com.supplychain.service.SuppliersService;

@RestController
@RequestMapping("/api/supply")
public class SupplyChainController  {
	
	
	@Autowired
	private SuppliersService suppliersService;
	
	
	@PostMapping()
	public ResponseEntity<ResponseStructure<Suppliers>> saveSupplier(@RequestBody Suppliers suppliers)
	{
		
		return suppliersService.saveSupplier(suppliers);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Suppliers>>> getAllSuppliers()
	{
		return suppliersService.getAllSuppliers();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Suppliers>> getSuppliersById(@PathVariable Integer id)
	{
		return suppliersService.getSuppliersById(id); 
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Suppliers>> updateSuppliers(@RequestBody Suppliers suppliers)
	{
		return suppliersService.updateSuppliers(suppliers);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteSuppliers(@PathVariable Integer id)
	{
		return suppliersService.deleteSuppliers(id);
	}
	
	 @GetMapping("/product/{productId}")
	    public ResponseEntity<ResponseStructure<Suppliers>> getSuppliersByProductId(@PathVariable int productId) {
	        return suppliersService.getSuppliersByProductId(productId);
	    }
	@GetMapping("/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Suppliers>>> 
			getSuppliersByPageAndSort(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field)
	{
		return suppliersService.getSuppliersByPageAndSort(pageNo, pageSize, field);
	}
}
