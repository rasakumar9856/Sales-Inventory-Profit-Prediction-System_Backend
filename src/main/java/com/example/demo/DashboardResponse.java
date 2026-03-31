package com.example.demo;

public class DashboardResponse {

    private double totalProfit;
    private long totalProducts;
    private int totalStock;

    public DashboardResponse(double totalProfit, long totalProducts, int totalStock) {
        this.totalProfit = totalProfit;
        this.totalProducts = totalProducts;
        this.totalStock = totalStock;
    }

    public double getTotalProfit() { return totalProfit; }
    public long getTotalProducts() { return totalProducts; }
    public int getTotalStock() { return totalStock; }
}
