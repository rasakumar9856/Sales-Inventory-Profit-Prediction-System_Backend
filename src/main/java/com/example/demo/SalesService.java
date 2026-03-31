package com.example.demo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalesService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private SaleRepo saleRepo;
    

    public Sale addSale(Long productId, int qty) {

        Product product = productRepo.findById(productId).orElseThrow();

        // profit calculation
        double profitPerItem = product.getSellingPrice() - product.getCostPrice();
        double totalProfit = profitPerItem * qty;

        // update stock
        product.setStock(product.getStock() - qty);
        productRepo.save(product);

        Sale sale = new Sale();
        sale.setProductId(productId);
        sale.setQuantity(qty);
        sale.setDate(LocalDate.now());
        sale.setProfit(totalProfit);

        return saleRepo.save(sale);
    }

    // prediction (simple)
    public double predictProfitByUser(String username) {

        // get only this user's sales
        List<Sale> sales = saleRepo.findByUserUsername(username);

        return sales.stream()
                .mapToDouble(Sale::getProfit)
                .sum();
    }
    	
//        List<Sale> sales = saleRepo.findAll();
//        double total = sales.stream().mapToDouble(Sale::getProfit).sum();
//        return total;
//        / (sales.size() == 0 ? 1 : sales.size());
    }
