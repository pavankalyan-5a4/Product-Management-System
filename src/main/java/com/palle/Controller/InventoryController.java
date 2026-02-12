package com.palle.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.palle.Entity.Product;
import com.palle.Service.InventoryService;

@RestController
@RequestMapping("/app")
public class InventoryController {

	//controller needs the service layer
	@Autowired
	private InventoryService service;
	
	//web service/Rest API
	//1.web service to insert
	
	@PostMapping("/insert")
	public ResponseEntity<Product> saveData(@RequestBody Product p) {
		Product p1=service.saveData(p);
		return ResponseEntity.ok(p1);
	}
	
	//2.web service to read all data
	@GetMapping("/readall")
	public List<Product> ReadAll() {
		List<Product> all=service.readAll();
		return all;
	}
	//3.web service to delete data
	@DeleteMapping("/delete/{pno}")
	public void deleteOneProduct(@PathVariable int pno) {
		service.deleteProduct(pno);
	}
	//4.web service to update the product
	@PutMapping("/update/{pno}")
	public Product updateProdect(@PathVariable int pno ,@RequestBody Product np) {
		Product p= service.updateProduct(pno, np);
		return p;
	}
	
	//5.web service to read one data
	@GetMapping("/read/{id}")
	public Product readOne(@PathVariable int id) {
		return service.readOne(id);
	}
	
}
