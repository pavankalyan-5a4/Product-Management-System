package com.palle.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.palle.Entity.Product;
import com.palle.Repository.InventoryRepository;

@Service
public class InventoryService {
	@Autowired //this is used inject the dependency in spring boot
	private InventoryRepository repository;
	//Business login
    //method to insert
	public Product saveData(Product p) {
		Product s=repository.save(p);
		return s;
	}
	
	//method to read all
	public List<Product> readAll() {
		List<Product> all= repository.findAll();
		return all;
	}

	//method to read one data with id
	public Product readOne(int no) {
		return repository.findById(no)
				.orElseThrow(() -> new RuntimeException("Product not found with id: " + no));
	}
	
	
	//method to delete one product
	public void deleteProduct(int id) {
		repository.deleteById(id);
	}
	//method to update the product by id
	public Product updateProduct(int id,Product np) {
		Optional<Product> temp=repository.findById(id);
		if(temp.isPresent()) {
			Product p= temp.get();
			p.setPname(np.getPname());
			p.setPprice(np.getPprice());
			p.setPqty(np.getPqty());
			return repository.save(p);
		}else {
			throw new RuntimeException("No prodeuct with id");
		}
	}
}
