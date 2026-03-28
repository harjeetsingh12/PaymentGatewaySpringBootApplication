package com.example.anujkumar.SpringBootApplications;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.anujkumar.SpringBootApplications.service.SpringService;

@SpringBootApplication
public class Application implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	@Autowired
	private SpringService springService;
	
	
//	public Application(SpringService springService) {
//		super();
//		this.springService = springService;
//	}


	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//SpringService ss = new SpringService();
		springService.payment();
	}

}
