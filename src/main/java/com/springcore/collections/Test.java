package com.springcore.collections;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;

public class Test {
	public static void main(String args[]) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/collections/collectionconfig.xml");
		Emp empdata = (Emp) context.getBean("emp1");
		
		//System.out.println(empdata);
		System.out.println(empdata.getName());
		System.out.println(empdata.getAddress());
		System.out.println(empdata.getCourse());
		System.out.println(empdata.getPhones());
		System.out.println(empdata.getProp());
	}
}
