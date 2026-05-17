package com.springcore.javaconfig;

//import org.springframework.stereotype.Component;

//@Component("ob")
public class Student {
	
	private String s;

	public String getS() {
		return s;
	}

	public void setS(String s) {
		this.s = s;
	}

	@Override
	public String toString() {
		return "Student [s=" + s + "]";
	}
	
	
}
