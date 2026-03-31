package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepo extends JpaRepository<Product, Long> {
	
	 List<Product> findByUserId(Long userId);

	
	 
	 @Query("SELECT SUM(p.stock) FROM Product p WHERE p.userId = :userId")
	    Integer getTotalStock(@Param("userId") Long userId);
}

