package com.encapsulation.www;

class MyName{
	private String nm = "Siva";
	
	public String getName() {
		return nm;
	}
	
	public void setName(String nn) {
		 nm = nn;
	}
}

public class Setter {
	public static void main(String[] args) {
		MyName n = new MyName();
		n.setName("Ganesh");
		System.out.println(n.getName());
		
	}
}
