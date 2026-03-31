package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepo extends JpaRepository<Sale, Long> {
	List<Sale> findByUserUsername(String username);

	Double getTotalProfitByUser(Long id);
}
