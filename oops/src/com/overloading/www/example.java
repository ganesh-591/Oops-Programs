package com.overloading.www;

class Method {
	void m1() {
		System.out.println("Method-1");
	}
	void m1(int a) {
		System.out.println("Method-2");
	}
	void m1(int a,int b) {
		System.out.println("Method-3");
	}
	void m1(int a,String b) {
		System.out.println("Method-4");
	}
	void m1(String a,String b) {
		System.out.println("Method-5");
	}
}
public class example {

	public static void main(String[] args) {
		Method m = new Method();
		m.m1();
		m.m1(2);
		m.m1(3,4);
		m.m1(1,"a");
		m.m1("a","b");
		
	}

}
