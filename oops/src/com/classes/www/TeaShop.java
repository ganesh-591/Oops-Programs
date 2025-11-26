package com.classes.www;

class Branch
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

 class TeaShop {

	public static void main(String[] args)
	{
		Branch b1 = new Branch("Tea-Tree",5,10);
		Branch b2 = new Branch("Tea-Adda",6,10);
		Branch b3 = new Branch("Neilofer",23,50);
		Branch b4 = new Branch("CoCo-Tea",12,15);
		System.out.println("Branch Details");
		System.out.println();
		b1.Display();
		b2.Display();
		b3.Display();
		b4.Display();
	}

}
