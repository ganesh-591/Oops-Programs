package com.abstractmethod.www;

abstract class Animal{
	abstract void sound();
	
	void eat() {
		System.out.println("Eat Bones");
	}
}

class Cat extends Animal {
	
	void sound() {
		System.out.println("Meow-Meow");
	}
	 
}

public class Example {
	public static void main(String[] args) {
	
	Cat a = new Cat();
	a.sound();
	a.eat();
	
	}
}
