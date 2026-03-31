package com.example.prediction;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.Sale;

public interface PredictionRpo {
	 List<Sale> findByUserIdAndDateAfter(Long userId, LocalDate date);
	}

