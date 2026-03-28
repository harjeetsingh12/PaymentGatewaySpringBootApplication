package com.example.anujkumar.SpringBootApplications.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RozorPaymentProcess {

	@GetMapping("/string")
	public String pay() {
		String payment = "Payment is successfully done";
		return payment;
	}
}
