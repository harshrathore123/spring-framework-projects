package com.springcore.lc;

public class TestInitDest {
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("Setting Name");
		this.name = name;
	}

	public TestInitDest() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "TestInitDest [name=" + name + "]";
	}
	
	public void display() {
		System.out.println("Calling init method");
	}
	
	public void finish() {
		System.out.println("Calling Destroy Method");
	}
}
