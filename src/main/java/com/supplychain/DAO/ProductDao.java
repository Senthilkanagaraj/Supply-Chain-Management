package com.supplychain.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.supplychain.entity.Customer;
import com.supplychain.entity.Product;
import com.supplychain.repository.ProductRepository;

@Repository
public class ProductDao {
	
	@Autowired
	private ProductRepository productRepository;
	
	public Product addProduct(Product product)
	{
		return productRepository.save(product);
	}
	public Optional<Product> getProductById(Integer id)
	{
		return productRepository.findById(id);
	}
	public List<Product> getAllProduct()
	{
		return productRepository.findAll();
	}
	public Product updateProduct(Product product)
	{
		return productRepository.save(product);
	}
	public void deleteProduct(Product product)
	{
		productRepository.delete(product);
		return;
	}
	 public List<Product> getProductsBySupplierId(int supplierId) {
	        return productRepository.getProductsBySupplierId(supplierId);
	    }
	public Page<Product> getProductByPageAndSort(int pageNo,int pageSize,String field)
	{
		return productRepository.findAll(PageRequest.of(pageNo, pageSize,Sort.by(field).ascending()));
	}
	public List<Product> getProductByStockQuantity(Integer quantity)
	{
		return productRepository.findByStockQuantity(quantity);
	}
}
             