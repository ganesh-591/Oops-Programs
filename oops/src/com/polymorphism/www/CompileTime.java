package com.polymorphism.www;

class Caluclation{
	int add(int a, int b) {
		return a+b;
	}
	double add(double a,double b) {
		return a-b;
	}
}
public class CompileTime {

	public static void main(String[] args) {
		Caluclation c = new Caluclation();
		System.out.println(c.add(1, 2));
		

	}

}
