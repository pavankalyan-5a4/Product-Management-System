package com.palle.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.palle.Entity.Product;


@Repository
public interface InventoryRepository extends JpaRepository<Product,Integer>{

	
//	programmers want to write logic for save,read,update and delete but jpa will write the logic
	
	
	
}
