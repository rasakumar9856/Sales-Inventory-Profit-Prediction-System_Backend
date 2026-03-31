package com.example.demo;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api")
	public class SalesController {

	    @Autowired
	    private SalesService service;

	    @Autowired
	    private ProductRepo productRepo;
	    
	    @Autowired
	    private ProductService ps;

	    @PostMapping("/product")
	    public Product addProduct(@RequestBody Product p){
	        return ps.addProduct(p);
	    }
	    
	    @PostMapping("products/{userId}")
	    public Product addProduct(@RequestBody Product product,
	                              @PathVariable Long userId) {
	        return ps.addProduct(product, userId);
	    }

	    @GetMapping("products/{userId}")
	    public List<Product> getUserProducts(@PathVariable Long userId) {
	        return ps.getUserProducts(userId);
	    }

	    @GetMapping("/products")
	    public List<Product> getProducts(){
	        return ps.getAllProducts();
	    }

	    @PostMapping("/sale")
	    public Sale addSale(@RequestParam Long productId,
	                        @RequestParam int qty){
	        return service.addSale(productId, qty);
	    }

	    @GetMapping("/predict")
	    public double predict() {

	        org.springframework.security.core.@Nullable Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	        String username = auth.getName(); // logged-in username

	        return service.predictProfitByUser(username);
	    }
	
}
