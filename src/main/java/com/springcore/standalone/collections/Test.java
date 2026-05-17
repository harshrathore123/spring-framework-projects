package com.springcore.standalone.collections;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/standalone/collections/standaloneconfig.xml");

		Person p = (Person) context.getBean("person");
		
		System.out.println(p.getFreinds());
		System.out.println(p.getFreinds().getClass().getName());
		System.out.println("----------------------------------------------");
		
		System.out.println(p.getFeesStructure());
		System.out.println(p.getFeesStructure().getClass().getName());
		System.out.println("-----------------------------------------------");
		
		System.out.println(p.getProps());
		System.out.println(p.getProps().getClass().getName());
		System.out.println("------------------------------------------------");
	}

}
