package com.springcore.ci;

public class Addition {
	private int a;
	private int b;
	private int c;

	public Addition(int a,int b){
		this.a = a;
		this.b = b;
		System.out.println("Constructor : int, int");
}

	public Addition(double a,double b,double c){
	this.a = (int) a;
	this.b = (int) b;
	this.c = (int) c;
	System.out.println("Constructor : double, double");
}


//	public Addition(String a,String b){
//	this.a = Integer.parseInt(a);
//	this.b = Integer.parseInt(b);
//	System.out.println("Constructor : String, String");
//}

	public void doSum(){
	System.out.println("a is: "+a);
	System.out.println("b is: "+b);
	System.out.println(a+b);
}

}
