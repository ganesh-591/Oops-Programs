package com.over_riding.www;

class Method{
	void m1(int a) {
		System.out.println("Parent-class");
	}
}
class Over extends Method{
	void m1() {
		System.out.println("Child-class");
	}
}
public class Example {

	public static void main(String[] args) {
		Over m = new Over();
		m.m1(6);
	}

}
