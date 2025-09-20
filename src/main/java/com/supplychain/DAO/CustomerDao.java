package com.supplychain.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.supplychain.entity.Customer;
import com.supplychain.repository.CustomerRepository;

@Repository
public class CustomerDao {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public Customer saveCustomer(Customer customer)
	{
		return customerRepository.save(customer);
	}
	public Optional<Customer> getCustomerById(Integer id)
	{
		return customerRepository.findById(id);
	}
	public List<Customer> getAllCustomer()
	{
		return customerRepository.findAll();
	}
	public Customer updateCustomer(Customer customer)
	{
		return customerRepository.save(customer);
	}
	public void deleteCustomer(Customer customer)
	{
		customerRepository.delete(customer);
		return;
	}
	public Customer getCustomerByPhoneNo(long phone) {
		return customerRepository.getCustomerByPhoneNo(phone);
	}
	
	public Customer getCustomerByOrder(int orderId) {
		return customerRepository.getCustomerByOrder(orderId);
	}
	public Page<Customer> getCustomerByPageAndSort(int pageNo,int pageSize,String field)
	{
		return customerRepository.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
}
