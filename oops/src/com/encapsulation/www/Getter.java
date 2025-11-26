package com.encapsulation.www;

class Name{
	private String nm = "Ganesh";

 public String getname() {
	 return nm;
 }
 }

public class Getter {

	public static void main(String[] args) {
		Name n = new Name();
		System.out.println(n.getname());

	}

}
