package com.example.crudmvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class CrudmvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudmvcApplication.class, args);
	}
}