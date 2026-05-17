package com.springcore.springbeanscope;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/springbeanscope/springbeanscopeconfig.xml");
		
//		Singtone Example
//		Student student = (Student) context.getBean("student");
//		System.out.println(student);
//		
//		Student student2 = (Student) context.getBean("student");
//		System.out.println(student2);
//		
//		
//		System.out.println(student.hashCode());
//		System.out.println(student2.hashCode());
//		//Hash Code For singleton
//		if(student.hashCode() == student2.hashCode()) {
//			System.out.println("This scope is singleton");
//		}
		
//		Prototype Example
//		Student student3 = (Student) context.getBean("student1");
//		System.out.println(student3);
//		
//		Student student4 = (Student) context.getBean("student1");
//		System.out.println(student4);
//		
//		System.out.println(student3.hashCode());
//		System.out.println(student4.hashCode());
//		
//		if(student3.hashCode() != student4.hashCode()) {
//			System.out.println("Scope is prototype");
//		}
		
//		Using Annotation
		Student student = (Student) context.getBean("student");
		System.out.println(student);
	}

}
