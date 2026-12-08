package com.example.inventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HealthController {
	 @GetMapping("/api/inventory/health")
	    public String checkHealth() {
	        return "Inventory Service is running successfully!";
	    }
	}

	

