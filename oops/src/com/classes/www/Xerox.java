package com.classes.www;

class Xbranch{
 String branchName;
 int paperSold;
 int price;

public Xbranch(String branchName,int paperSold,int price){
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
class Xerox {
 public static void main(String[] args)
 {
     System.out.println("XEROX-DETAIL");
     Xbranch b1 = new Xbranch("XYZ",10,2);
     Xbranch b2 = new Xbranch("UBIQUE",12,3);
     Xbranch b3 = new Xbranch("BEST",14,5);
     Xbranch b4 = new Xbranch("MYSIDE",20,3);
     b1.Display();
     b2.Display();
     b3.Display();
     b4.Display();
     
 }
}
