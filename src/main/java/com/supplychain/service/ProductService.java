package com.supplychain.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.supplychain.DAO.ProductDao;
import com.supplychain.DTO.ResponseStructure;
import com.supplychain.Exceptions.IdNotFoundException;
import com.supplychain.Exceptions.NoRecordAvailableException;
import com.supplychain.entity.Customer;
import com.supplychain.entity.Product;
import com.supplychain.entity.Product;
import com.supplychain.entity.Suppliers;
import com.supplychain.repository.SuppliersRepository;

@Service
public class ProductService {

    @Autowired
    private ProductDao productDao;

    @Autowired
    private SuppliersRepository suppliersRepository;

    public ResponseEntity<ResponseStructure<Product>> addProduct(Product product) 
	{
	    if (product.getSupplier() == null || product.getSupplier().getId() == 0) 
	    {
	        throw new IdNotFoundException("Supplier id missing!");
	    }

	    Optional<Suppliers> opt = suppliersRepository.findById(product.getSupplier().getId());
	    if (opt.isPresent()) 
	    {
	        product.setSupplier(opt.get());

	        ResponseStructure<Product> response = new ResponseStructure<>();
	        response.setStatusCode(HttpStatus.CREATED.value());
	        response.setMessage("Product saved Successfully!");
	        response.setData(productDao.addProduct(product));
	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    } 
	    else 
	    {
	        throw new IdNotFoundException("Supplier Id not found: " + product.getSupplier().getId());
	    }
	}



    public ResponseEntity<ResponseStructure<Product>> getProductById(Integer id)
    {
    	Optional<Product> opt=productDao.getProductById(id);
    	ResponseStructure<Product> res=new ResponseStructure<Product>();
    	if(opt.isPresent())
    	{
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Produt fetch by id");
    		res.setData(opt.get());
    		return new ResponseEntity<ResponseStructure<Product>>(res, HttpStatus.OK);
    	}
    	else
    	{
    		throw new IdNotFoundException("No Id Found ");
    	}
    }
    public ResponseEntity<ResponseStructure<List<Product>>> getAllProduct()
	{
		ResponseStructure<List<Product>> res=new ResponseStructure<List<Product>>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Fetched All Product");
		res.setData(productDao.getAllProduct());
		return new ResponseEntity<ResponseStructure<List<Product>>>(res, HttpStatus.OK);
	}
    public ResponseEntity<ResponseStructure<Product>> updateProduct(Product product)
	{
		ResponseStructure<Product> res=new ResponseStructure<Product>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Product Updated");
		res.setData(productDao.updateProduct(product));
		return new ResponseEntity<ResponseStructure<Product>>(res, HttpStatus.OK);
	}
    public ResponseEntity<ResponseStructure<String>> deleteProduct(Integer id)
	{
		Optional<Product> opt=productDao.getProductById(id);
		ResponseStructure<String> res=new ResponseStructure<String>();
		if(opt.isPresent())
		{
			res.setData("Record with id: "+id+"is been deleted");
			res.setMessage("Deleted Supplier");
			res.setStatusCode(HttpStatus.OK.value());
			productDao.deleteProduct(opt.get());
			return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("ID not found");
		}
	}
    public ResponseEntity<ResponseStructure<List<Product>>> getProductsBySupplierId(int supplierId) {
        List<Product> list = productDao.getProductsBySupplierId(supplierId);
        if(list.isEmpty()) throw new NoRecordAvailableException("No products found for supplier id: " + supplierId);
        ResponseStructure<List<Product>> res = new ResponseStructure<>();
        res.setStatusCode(HttpStatus.OK.value());
        res.setMessage("Products retrieved by supplier id");
        res.setData(list);
        return new ResponseEntity<>(res, HttpStatus.OK);
    }
    public ResponseEntity<ResponseStructure<Page<Product>>> getProductByPageAndSort(int pageNo,int pageSize,String field)
	{
		ResponseStructure<Page<Product>> res=new ResponseStructure<Page<Product>>();
		Page<Product> pages=productDao.getProductByPageAndSort(pageNo, pageSize, field);
		if(!pages.isEmpty())
		{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Product are sorted in ascending order");
			res.setData(pages);
			return new ResponseEntity<ResponseStructure<Page<Product>>>(res, HttpStatus.OK);
		}
		else
		{
			throw new NoRecordAvailableException("No Record Available");
		}
	}
    public ResponseEntity<ResponseStructure<List<Product>>> getProductByStockQuantity(int quantity)
    {
    	List<Product> list=productDao.getProductByStockQuantity(quantity);
    	ResponseStructure<List<Product>> res=new ResponseStructure<List<Product>>();
    	if(!list.isEmpty())
    	{
    		res.setStatusCode(HttpStatus.OK.value());
    		res.setMessage("Product found by the stock");
    		res.setData(list);
    		return new ResponseEntity<ResponseStructure<List<Product>>>(res, HttpStatus.OK);
    	}
    	else
    	{
    		throw new NoRecordAvailableException("No record available");
    	}
    }
}
