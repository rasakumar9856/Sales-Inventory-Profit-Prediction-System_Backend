//package com.example.demo;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//
//
//@Service
//public class PredictionService {
//
//    @Autowired
//    private SaleRepo saleRepo;
//
//    @Autowired
//    private ProductRepo productRepo;
//
//    @Autowired
//    private UserRepository userRepo;
//    
//   
//
//    // ✅ No self-injection, no class-level PredictionResponse field
//
//    public PredictionResponse predictNextMonth() {
//        String username = SecurityContextHolder
//                .getContext()
//                .getAuthentication()
//                .getName();
//
//        User user = userRepo.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Long userId = user.getId();
//
//        Double profit = saleRepo.getTotalProfitByUser(userId);
//        Integer stock = productRepo.getTotalStock(userId);
//
//        return new PredictionResponse(
//                profit != null ? profit : 0,
//                stock != null ? stock : 0
//        );
//    }
//    }
package com;


