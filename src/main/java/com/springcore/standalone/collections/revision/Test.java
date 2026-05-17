package com.springcore.standalone.collections.revision;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String args[]) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/standalone/collections/revision/revstandaloneconfig.xml");
		Family familydetail = (Family) context.getBean("family");
		
		System.out.println(familydetail.getFamilyMemberName());
		System.out.println(familydetail.getFamilyMemberName().getClass().getName());
		System.out.println("--------------------------------------");
		
		System.out.println(familydetail.getFamilyMemberAge());
		System.out.println(familydetail.getFamilyMemberAge().getClass().getName());
		System.out.println("---------------------------------------");
		
		System.out.println(familydetail.getFamilyDetail());
		System.out.println(familydetail.getFamilyDetail().getClass().getName());
		System.out.println("---------------------------------------");
		
	}
}
