package com.supplychain.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.supplychain.DTO.ResponseStructure;
import com.supplychain.entity.Customer;
import com.supplychain.entity.Suppliers;
import com.supplychain.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	@PostMapping
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(@RequestBody Customer customer)
	{
		return customerService.saveCustomer(customer);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Customer>> getCustomerById(@PathVariable int id)
	{
		return customerService.getCustomerById(id);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomer()
	{
		return customerService.getAllCustomer();
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Customer>> updateCustomer(@RequestBody Customer customer)
	{
		return customerService.updateCustomer(customer);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteCustomer(@PathVariable Integer id)
	{
		return customerService.deleteCustomer(id);
	}
	@GetMapping("/phone/{phone}")
	public ResponseEntity<ResponseStructure<Customer>> getCustomerByPhoneNo(@PathVariable long phone){
		return customerService.getCustomerByPhone(phone);
	}
	@GetMapping("/orderId/{id}")
	public ResponseEntity<ResponseStructure<Customer>> getCustomerByOrder(@PathVariable int orderId){
		return customerService.getCustomerByOrder(orderId);
	}
	@GetMapping("/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Customer>>> 
			getCustomerByPageAndSort(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field)
	{
		return customerService.getCustomerByPageAndSort(pageNo, pageSize, field);
	}
}
