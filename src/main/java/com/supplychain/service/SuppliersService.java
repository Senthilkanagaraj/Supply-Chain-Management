package com.supplychain.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.supplychain.DAO.SuppliersDao;
import com.supplychain.DTO.ResponseStructure;
import com.supplychain.Exceptions.IdNotFoundException;
import com.supplychain.Exceptions.NoRecordAvailableException;
import com.supplychain.entity.Suppliers;

@Service
public class SuppliersService {
	
	@Autowired
	private SuppliersDao suppliersDao;
	
	public ResponseEntity<ResponseStructure<Suppliers>> saveSupplier(Suppliers suppliers)
	{
		ResponseStructure<Suppliers> res=new ResponseStructure<Suppliers>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Suppliers added");
		res.setData(suppliersDao.saveSupplier(suppliers));
		return new ResponseEntity<ResponseStructure<Suppliers>>(res, HttpStatus.CREATED);
	}
	public ResponseEntity<ResponseStructure<List<Suppliers>>> getAllSuppliers(){
		ResponseStructure<List<Suppliers>> res=new ResponseStructure<List<Suppliers>>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Fetched all suppliers successfully");
		res.setData(suppliersDao.getAllSuppliers());
		return new ResponseEntity<ResponseStructure<List<Suppliers>>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Suppliers>> getSuppliersById(Integer id)
	{
		Optional<Suppliers> opt=suppliersDao.getSuppliersById(id);
		ResponseStructure<Suppliers> res=new ResponseStructure<Suppliers>();
		if(opt.isPresent())
		{
			res.setData(opt.get());
			res.setMessage("Supplier Found");
			res.setStatusCode(HttpStatus.OK.value());
			return new ResponseEntity<ResponseStructure<Suppliers>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("No Id Found");
		}
	}
	public ResponseEntity<ResponseStructure<Suppliers>> updateSuppliers(Suppliers suppliers)
	{
		ResponseStructure<Suppliers> res=new ResponseStructure<Suppliers>();
		res.setData(suppliersDao.updateSuppliers(suppliers));
		res.setMessage("Supplier Updated");
		res.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStructure<Suppliers>>(res, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<String>> deleteSuppliers(Integer id)
	{
		Optional<Suppliers> opt=suppliersDao.getSuppliersById(id);
		ResponseStructure<String> res=new ResponseStructure<String>();
		if(opt.isPresent())
		{
			res.setData("Record with id: "+id+"is been deleted");
			res.setMessage("Deleted Supplier");
			res.setStatusCode(HttpStatus.OK.value());
			suppliersDao.deleteSuppliers(opt.get());
			return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException("ID not found");
		}
	}
	 public ResponseEntity<ResponseStructure<Suppliers>> getSuppliersByProductId(int productId) {
	        Optional<Suppliers> opt = suppliersDao.getSupplierByProductId(productId);
	        if(opt.isPresent()) {
	            ResponseStructure<Suppliers> res = new ResponseStructure<>();
	            res.setData(opt.get());
	            res.setMessage("Supplier found by product id");
	            res.setStatusCode(HttpStatus.OK.value());
	            return new ResponseEntity<>(res, HttpStatus.OK);
	        } else throw new IdNotFoundException("Supplier not found for product id: " + productId);
	    }
	public ResponseEntity<ResponseStructure<Page<Suppliers>>> getSuppliersByPageAndSort(int pageNo,int pageSize,String field)
	{
		ResponseStructure<Page<Suppliers>> res=new ResponseStructure<Page<Suppliers>>();
		Page<Suppliers> pages=suppliersDao.getSuppliersByPageAndSort(pageNo, pageSize, field);
		if(!pages.isEmpty())
		{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Books sorted in Ascending Order");
			res.setData(pages);
			return new ResponseEntity<ResponseStructure<Page<Suppliers>>>(res, HttpStatus.OK);
		}
		else
		{
			throw new NoRecordAvailableException("No Record Available");
		}
	}
}
