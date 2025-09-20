package com.supplychain.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.supplychain.entity.Orders;
import com.supplychain.entity.Product;
import com.supplychain.repository.OrdersRepository;

@Repository
public class OrderDao {
	
	@Autowired
	private OrdersRepository ordersRepository;
	
	public Orders saveOrders(Orders orders)
	{
	   return ordersRepository.save(orders);
	}
	public Optional<Orders> getOrdersById(Integer id)
	{
		return ordersRepository.findById(id);
	}
	public List<Orders> getAllOrders()
	{
		return ordersRepository.findAll();
	}
	public Orders updateOrders(Orders orders)
	{
		return ordersRepository.save(orders);
	}
	public void deleteOrders(Orders orders)
	{
		ordersRepository.delete(orders);
		return;
	}
	public Optional<Orders> getOrderByTrackingNumber(long trackingNumber) {
        return ordersRepository.findByTrackingNumber(trackingNumber);
    }
    
    public List<Orders> getOrdersWithAmountGreaterThan(double totalAmount) {
        return ordersRepository.findBytotalAmountGreaterThan(totalAmount);
    }
    
    public List<Orders> getOrdersByStatus(String status) {
        return ordersRepository.findByStatus(status);
    }
    
    public List<Orders> getOrdersByCustomerId(int customerId) {
        return ordersRepository.getOrdersByCustomerId(customerId);
    }
    public Page<Orders> getOrdersByPaginationAndSorting(int pageNumber, int pageSize, String field) {
        return ordersRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
    }
}
