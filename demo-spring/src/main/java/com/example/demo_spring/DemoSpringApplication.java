package com.example.demo_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoSpringApplication {

	public static void main(String[] args) {

//		Load IoC Container
		ApplicationContext context = SpringApplication.run(DemoSpringApplication.class, args);
//		Manually Create the Object, so it's our responsibility to manage it like destroy the object
//		Dev dev = new Dev();
//		dev.build();

		Dev dev = context.getBean(Dev.class);
		dev.build();
	}

}
