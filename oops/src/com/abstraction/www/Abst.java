package com.abstraction.www;

abstract class Shape{
	abstract public void draw();
	
}
class Circle extends Shape{
	public void draw() {
		System.out.println("it is a circle");
	}
}
public class Abst {

	public static void main(String[] args) {
		Shape s = new Circle();
		s.draw();
		

	}

}
