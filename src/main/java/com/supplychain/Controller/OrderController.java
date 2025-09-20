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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.supplychain.DTO.ResponseStructure;
import com.supplychain.entity.Orders;
import com.supplychain.entity.Product;
import com.supplychain.service.OrderService;

@RestController
@RequestMapping("/api/order")
public class OrderController 
{
	@Autowired
	private OrderService orderService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Orders>> saveOrders(@RequestBody Orders orders)
	{
		return orderService.saveOrders(orders);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Orders>> getOrdersById(@PathVariable Integer id)
	{
		return orderService.getOrdersById(id);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Orders>>> getAllProduct()
	{
		return orderService.getAllOrders();
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Orders>> updateProduct(@RequestBody Orders orders)
	{
		return orderService.updateOrders(orders);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteProduct(@PathVariable Integer id)
	{
		return orderService.deleteOrders(id);
	}
	 @GetMapping("/by-tracking/{trackingNumber}")
	    public ResponseEntity<ResponseStructure<Orders>> getOrderByTrackingNumber(@PathVariable long trackingNumber) {
	        return orderService.getOrderByTrackingNumber(trackingNumber);
	    }

	    @GetMapping("/amount-greater/{amount}")
	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersWithAmountGreaterThan(@PathVariable double amount) {
	        return orderService.getOrdersWithAmountGreaterThan(amount);
	    }

	    @GetMapping("/by-status/{status}")
	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByStatus(@PathVariable String status) {
	        return orderService.getOrdersByStatus(status);
	    }

	    @GetMapping("/by-customer/{customerId}")
	    public ResponseEntity<ResponseStructure<List<Orders>>> getOrdersByCustomerId(@PathVariable int customerId) {
	        return orderService.getOrdersByCustomerId(customerId);
	    }
	    @GetMapping("/{pageNumber}/{pageSize}/{field}")
	    public ResponseEntity<ResponseStructure<Page<Orders>>> getOrdersByPaginationAndSorting(
	            @PathVariable int pageNumber,
	            @PathVariable int pageSize,
	            @PathVariable String field) {
	        return orderService.getOrdersByPaginationAndSorting(pageNumber, pageSize, field);
	    }
}
