package com.sub26;

public class Overloading {
	
	
	//method overload -- compile 
	static int add(int a, int b) {
		System.out.println("int addition");
		return a+b;
	}
	static float add(int a, float b) {
		System.out.println("int and float addition");
		return a+b;
	}
	static float add(float a,float b) {
		System.out.println("float and float addition");
		return a+b;
	}
	public static void main(String[] args) {
		
		
		
		int a = 65, b=24;
		float c= 34f, d= 45.55f;
		
		
		System.out.println(add(a,b) );
		System.out.println(add(a,c) );
		System.out.println(add(c,d));
	}

}
