package com.springcore.auto.wire;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;

public class Test {
	public static void main(String args[]) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/auto/wire/autowiconfig.xml");
		Emp emp1 = context.getBean("emp",Emp.class);
		
		System.out.println(emp1);
	}
}
