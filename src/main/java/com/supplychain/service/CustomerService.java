package com.supplychain.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.supplychain.DAO.CustomerDao;
import com.supplychain.DTO.ResponseStructure;
import com.supplychain.Exceptions.IdNotFoundException;
import com.supplychain.Exceptions.NoRecordAvailableException;
import com.supplychain.entity.Customer;
import com.supplychain.entity.Suppliers;

@Service
public class CustomerService 
{
	@Autowired
	private CustomerDao customerDao;
	
	public ResponseEntity<ResponseStructure<Customer>> saveCustomer(Customer customer)
	{
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Customer Saved Successfully");
		res.setData(customerDao.saveCustomer(customer));
		return new ResponseEntity<ResponseStructure<Customer>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Customer>> getCustomerById(Integer id)
	{
		Optional<Customer> opt= customerDao.getCustomerById(id);
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		if(opt.isPresent())
		{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Customer Fetched by id");
			res.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Customer>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("ID not found");
		}
	}
	public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomer()
	{
		ResponseStructure<List<Customer>> res=new ResponseStructure<List<Customer>>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Fetched All Customer");
		res.setData(customerDao.getAllCustomer());
		return new ResponseEntity<ResponseStructure<List<Customer>>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Customer>> updateCustomer(Customer customer)
	{
		ResponseStructure<Customer> res=new ResponseStructure<Customer>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Customer Updated");
		res.setData(customerDao.updateCustomer(customer));
		return new ResponseEntity<ResponseStructure<Customer>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<String>> deleteCustomer(Integer id)
	{
		Optional<Customer> opt=customerDao.getCustomerById(id);
		ResponseStructure<String> res=new ResponseStructure<String>();
		if(opt.isPresent())
		{
			res.setData("Record with id: "+id+"is been deleted");
			res.setMessage("Deleted Supplier");
			res.setStatusCode(HttpStatus.OK.value());
			customerDao.deleteCustomer(opt.get());
			return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("ID not found");
		}
	}
	public ResponseEntity<ResponseStructure<Customer>> getCustomerByPhone(long phone){
		Customer customer = customerDao.getCustomerByPhoneNo(phone);
		ResponseStructure<Customer> response = new ResponseStructure<>();
		if(customer!=null) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Customer has been fetched successfully");
			response.setData(customer);
			return new ResponseEntity<ResponseStructure<Customer>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("phoneNo not found");
		}
	
	public ResponseEntity<ResponseStructure<Customer>> getCustomerByOrder(int orderId){
		Customer customer = customerDao.getCustomerByOrder(orderId);
		ResponseStructure<Customer> response = new ResponseStructure<>();
		if(customer!=null) {
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Customer has been fetched successfully");
			response.setData(customer);
			return new ResponseEntity<ResponseStructure<Customer>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("order not found");

	}
	public ResponseEntity<ResponseStructure<Page<Customer>>> getCustomerByPageAndSort(int pageNo,int pageSize,String field)
	{
		ResponseStructure<Page<Customer>> res=new ResponseStructure<Page<Customer>>();
		Page<Customer> pages=customerDao.getCustomerByPageAndSort(pageNo, pageSize, field);
		if(!pages.isEmpty())
		{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Books sorted in Ascending Order");
			res.setData(pages);
			return new ResponseEntity<ResponseStructure<Page<Customer>>>(res, HttpStatus.OK);
		}
		else
		{
			throw new NoRecordAvailableException("No Record Available");
		}
	}
}
