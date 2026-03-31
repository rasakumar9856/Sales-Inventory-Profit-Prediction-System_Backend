package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private SaleRepo saleRepo;

    @Autowired
    private ProductRepo productRepo;

    public DashboardResponse getDashboard() {

        List<Sale> sales = saleRepo.findAll();

        double totalProfit = 0;

        for (Sale sale : sales) {

            Product product = productRepo
                    .findById(sale.getProductId())
                    .orElse(null);

            if (product != null) {
                double profitPerUnit =
                        product.getSellingPrice() - product.getCostPrice();

                totalProfit += profitPerUnit * sale.getQuantity();
            }
        }

        long totalProducts = productRepo.count();

        int totalStock = productRepo.findAll()
                .stream()
                .mapToInt(Product::getStock)
                .sum();

        return new DashboardResponse(totalProfit, totalProducts, totalStock);
    }
}
