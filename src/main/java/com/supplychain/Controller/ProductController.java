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
import com.supplychain.entity.Product;
import com.supplychain.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController 
{
	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Product>> addProduct(@RequestBody Product product)
	{
		return productService.addProduct(product);
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Product>> getProductById(@PathVariable Integer id)
	{
		return productService.getProductById(id);
	}
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Product>>> getAllProduct()
	{
		return productService.getAllProduct();
	}
	@PutMapping
	public ResponseEntity<ResponseStructure<Product>> updateProduct(@RequestBody Product product)
	{
		return productService.updateProduct(product);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteProduct(@PathVariable Integer id)
	{
		return productService.deleteProduct(id);
	}
	 @GetMapping("/by-supplier/{supplierId}")
	 public ResponseEntity<ResponseStructure<List<Product>>> getProductsBySupplierId(@PathVariable int supplierId) {
	        return productService.getProductsBySupplierId(supplierId);
	    }
	@GetMapping("/{pageNo}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Product>>> 
			getProductByPageAndSort(@PathVariable int pageNo,@PathVariable int pageSize,@PathVariable String field)
	{
		return productService.getProductByPageAndSort(pageNo, pageSize, field);
	}
	@GetMapping("/stock/{quantity}")
	public ResponseEntity<ResponseStructure<List<Product>>> getProductByStockQuantity(@PathVariable Integer quantity)
	{
		return productService.getProductByStockQuantity(quantity);
	}
}
