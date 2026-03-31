package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;
    
//    @Autowired
//    private PredictionResponse preResp;
//    
    @Autowired
    private  UserRepository userRepo;
   
    // ✅ Add Product

    public Product addProduct(Product product) {

        String username = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        product.setUserId(user.getId());

        return productRepo.save(product);
    }


    // ✅ Get All Products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }
    
 // ✅ Add product with user
    public Product addProduct(Product product, Long userId) {
        product.setUserId(userId);
        return productRepo.save(product);
    }

    // ✅ Get only user products
    public List<Product> getUserProducts(Long userId) {
        return productRepo.findByUserId(userId);
    }

    // ✅ Get Single Product
    public Product getProductById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ Update Product
    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = getProductById(id);

        product.setName(updatedProduct.getName());
        product.setCostPrice(updatedProduct.getCostPrice());
        product.setSellingPrice(updatedProduct.getSellingPrice());
        product.setStock(updatedProduct.getStock());
        product.setImage(updatedProduct.getImage());

        return productRepo.save(product);
    }

    // ✅ Delete Product
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    // ✅ Update Stock (Used internally)
    public void reduceStock(Long productId, int qty) {
        Product product = getProductById(productId);

        if (product.getStock() < qty) {
            throw new RuntimeException("Not enough stock");
        }

        product.setStock(product.getStock() - qty);
        productRepo.save(product);
    }
    
    
}
