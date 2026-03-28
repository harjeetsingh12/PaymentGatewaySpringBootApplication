package com.example.anujkumar.SpringBootApplications.service;

import org.springframework.stereotype.Component;

@Component
public class SpringService {

	public String payment() {
		String payment ="payment is yet to done:";
		System.out.println("Payment is : "+payment);
		return payment;
	}
}
