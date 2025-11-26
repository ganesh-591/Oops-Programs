package com.inheritance.www;

class Owner{
	String name = "Ganesh";
	int age = 22;
	
	public void display() {
		
		System.out.println(name);
	}
}

class Branch extends Owner
{
	String branchName;
	int cups_sold;
	int price;
	
	public Branch(String branchName,int cups_sold,int price) {
		this.branchName=branchName;
		this.cups_sold = cups_sold;
		this.price = price;
		
	}
	public void Display(){
		System.out.println("Branch-Name = "+branchName);
		System.out.println("Cups-Sold = "+cups_sold);
		System.out.println("Cup-Price = "+price);
		System.out.println();
		
	}
	
}
class Xebranch extends Owner{
	 String branchName;
	 int paperSold;
	 int price;

	public Xebranch(String branchName,int paperSold,int price)
	{
	 this.branchName = branchName;
	 this.paperSold = paperSold;
	 this.price = price;
	 System.out.println();
	 
	}
	public int revenue(){
	   return(paperSold*price);
	}

	public void Display(){
	 System.out.println("Branch-Name = "+branchName);
	 System.out.println("Paper-Sold = "+paperSold);
	 System.out.println("Price = "+price);
	 System.out.println("Revenue = "+revenue());
	 System.out.println();
	}
	}

 class tea_xerox {

	public static void main(String[] args)
	{
		Owner o1 = new Owner();
		
		o1.display();
		System.out.println();
		
//		Branch b1 = new Branch("Tea-Tree",5,10);
//		Branch b2 = new Branch("Tea-Adda",6,10);
//		Branch b3 = new Branch("Neilofer",23,50);
//		Branch b4 = new Branch("CoCo-Tea",12,15);
//		System.out.println("Branch Details");
//		System.out.println();
//		b1.Display();
//		b2.Display();
//		b3.Display();
//		b4.Display();
	    System.out.println("XEROX-DETAIL");
	    Xebranch b1 = new Xebranch("XYZ",10,2);
	    Xebranch b2 = new Xebranch("UBIQUE",12,3);
	    Xebranch b3 = new Xebranch("BEST",14,5);
	    Xebranch b4 = new Xebranch("MYSIDE",20,3);
	    b1.Display();
	     b2.Display();
	     b3.Display();
	     b4.Display();
	     
	}

}
