package com.springcore.lc;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
public class Test {
	public static void main(String args[]) {
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lc/lconfig.xml");
//		TestInitDest ti = (TestInitDest) context.getBean("test1");	
//		System.out.println(ti);
		context.registerShutdownHook();
		
//		System.out.println("+++++++++++++++++++++++++++++");
//		Pepsi p = (Pepsi) context.getBean("p1");
		
		Example example = (Example) context.getBean("e1");
		System.out.println(example);
	}
}
