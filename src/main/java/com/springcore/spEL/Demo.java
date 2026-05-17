package com.springcore.spEL;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {
	@Value("#{2+4}")
	private int x;
	
	@Value("#{2-4+6*2}")
	private int y;
	public int getX() {
		return x;
	}
	
//	Using Method in expression
	@Value("#{T(java.lang.Math).sqrt(16)}")
	private double z;	
	
//	Using Variable in expression
	@Value("#{T(java.lang.Math).E}")
	private double e;
	
//	Using Object in expression
	@Value("#{new java.lang.String('Harsh Rathore')}")
	private String name;
	
//	Using Boolean in expression
	@Value("#{3>1}")
	private boolean isGreater;
	
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}	
	
	public double getZ() {
		return z;
	}
	public void setZ(int z) {
		this.z = z;
	}
	public double getE() {
		return e;
	}
	public void setE(int e) {
		this.e = e;
	}	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Demo [x=" + x + ", y=" + y + ", z=" + z + ", e=" + e + ", name=" + name + ", isGreater = " + isGreater + "]";
	}
	
	
	
	
	
}
