package com.supplychain.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.supplychain.DAO.OrderDao;
import com.supplychain.DTO.ResponseStructure;
import com.supplychain.Exceptions.IdNotFoundException;
import com.supplychain.Exceptions.NoRecordAvailableException;
import com.supplychain.entity.Customer;
import com.supplychain.entity.Orders;
import com.supplychain.entity.Product;
import com.supplychain.repository.CustomerRepository;
import com.supplychain.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService 
{
	@Autowired
	private OrderDao orderDao;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private ProductRepository productRepository;
	

	public ResponseEntity<ResponseStructure<Orders>> saveOrders(Orders orders) {
	    double totalAmount = 0.0;

	    if (orders.getCustomer() != null && orders.getCustomer().getId() != 0) {
	        Optional<Customer> optionalCustomer = customerRepository.findById(orders.getCustomer().getId());
	        if (optionalCustomer.isPresent()) {
	            Customer customer = optionalCustomer.get();
	            orders.setCustomer(customer);
	        } else {
	            throw new IdNotFoundException("Customer not found with ID " + orders.getCustomer().getId());
	        }
	    } else {
	        throw new NoRecordAvailableException("Customer information is not available");
	    }

	    if (orders.getProducts() != null && !orders.getProducts().isEmpty()) {
	        for (Product productInOrder : orders.getProducts()) {
	            Optional<Product> optionalProduct = productRepository.findById(productInOrder.getId());
	            if (optionalProduct.isPresent()) {
	                Product product = optionalProduct.get();
	                productInOrder.setPrice(product.getPrice());
	                productInOrder.setName(product.getName());
	                productInOrder.setStockQuantity(product.getStockQuantity());
	                productInOrder.setSupplier(product.getSupplier());

	                if (product.getPrice() != 0.0) {
	                    totalAmount += product.getPrice();
	                }
	            }
	        }
	    }

	    // Set additional order fields
	    orders.setTotalAmount(totalAmount);
	    orders.setOrderDate(LocalDate.now());
	    orders.setStatus("PLACED");
	    orders.setTrackingNumber(generateTrackingNumber());  // <-- set tracking number

	    Orders savedOrder = orderDao.saveOrders(orders);

	    ResponseStructure<Orders> res = new ResponseStructure<>();
	    res.setStatusCode(HttpStatus.CREATED.value());
	    res.setMessage("Orders Saved successful");
	    res.setData(savedOrder);

	    return new ResponseEntity<>(res, HttpStatus.CREATED);
	}

	private long generateTrackingNumber() {
	    return System.currentTimeMillis(); 
	}





	public ResponseEntity<ResponseStructure<Orders>> getOrdersById(Integer id)
	{
		Optional<Orders> opt= orderDao.getOrdersById(id);
		ResponseStructure<Orders> res=new ResponseStructure<Orders>();
		if(opt.isPresent())
		{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Orders Fetched");
			res.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Orders>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("No Id Found");
		}
	}
	 public ResponseEntity<ResponseStructure<List<Orders>>> getAllOrders()
		{
			ResponseStructure<List<Orders>> res=new ResponseStructure<List<Orders>>();
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Fetched All Orders");
			res.setData(orderDao.getAllOrders());
			return new ResponseEntity<ResponseStructure<List<Orders>>>(res, HttpStatus.OK);
		}
	 public ResponseEntity<ResponseStructure<Orders>> updateOrders(Orders orders)
		{
			ResponseStructure<Orders> res=new ResponseStructure<Orders>();
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product Updated");
			res.setData(orderDao.updateOrders(orders));
			return new ResponseEntity<ResponseStructure<Orders>>(res, HttpStatus.OK);
		}
	    public ResponseEntity<ResponseStructure<String>> deleteOrders(Integer id)
		{
			Optional<Orders> opt=orderDao.getOrdersById(id);
			ResponseStructure<String> res=new ResponseStructure<String>();
			if(opt.isPresent())
			{
				res.setData("Record with id: "+id+"is been deleted");
				res.setMessage("Deleted orders");
				res.setStatusCode(HttpStatus.OK.value());
				orderDao.deleteOrders(opt.get());
				return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
			}
			else
			{
				throw new IdNotFoundException("ID not found");
			}
		}
	    public ResponseEntity<ResponseStructure<Orders>> getOrderByTrackingNumber(long trackingNumber) {
	        Optional<Orders> opt = orderDao.getOrderByTrackingNumber(trackingNumber);
	        if(opt.isPresent()) {
	            ResponseStructure<Orders> res = new ResponseStructure<>();
	            res.setData(opt.get());
	            res.setMessage("Order found by tracking number");
	            res.setStatusCode(HttpStatus.OK.value());
	            return new ResponseEntity<>(res, HttpStatus.OK);
	        } else throw new IdNotFoundException("Order not found with tracking number: " + trackingNumber);
	    }

	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersWithAmountGreaterThan(double amount) {
	        List<Orders> list = orderDao.getOrdersWithAmountGreaterThan(amount);
	        if(list.isEmpty()) throw new NoRecordAvailableException("No orders found with amount greater than: " + amount);
	        ResponseStructure<List<Orders>> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Orders retrieved with amount greater than " + amount);
	        res.setData(list);
	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }

	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByStatus(String status) {
	        List<Orders> list = orderDao.getOrdersByStatus(status);
	        if(list.isEmpty()) throw new NoRecordAvailableException("No orders found with status: " + status);
	        ResponseStructure<List<Orders>> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Orders retrieved by status");
	        res.setData(list);
	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }

	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByCustomerId(int customerId) {
	        List<Orders> list = orderDao.getOrdersByCustomerId(customerId);
	        if(list.isEmpty()) throw new NoRecordAvailableException("No orders found for customer id: " + customerId);
	        ResponseStructure<List<Orders>> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Orders retrieved by customer id");
	        res.setData(list);
	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }
	    public ResponseEntity<ResponseStructure<Page<Orders>>> getOrdersByPaginationAndSorting(int pageNumber, int pageSize, String field) {
	        Page<Orders> pages = orderDao.getOrdersByPaginationAndSorting(pageNumber, pageSize, field);
	        if(pages.isEmpty()) throw new NoRecordAvailableException("No orders available");
	        ResponseStructure<Page<Orders>> res = new ResponseStructure<>();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Orders retrieved with pagination");
	        res.setData(pages);
	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }
}
