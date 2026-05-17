package com.springcore.javaconfig;

import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


//@ComponentScan(basePackages = "com.springcore.javaconfig")
@Configuration()
public class Javaconfig {
	
	@Bean(name="ob")
	public Student getStudent() {
		
		Student student = new Student();
		return student;
	}
}
