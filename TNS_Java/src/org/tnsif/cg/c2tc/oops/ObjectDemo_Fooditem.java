package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_Fooditem {
	//variable
	String name;
	double price;
	String category;
	
	void displayDetails()
	{
		System.out.println("Foodname:" +name);
		System.out.println("Price:" +price);
		System.out.println("Category:" +category);
		System.out.println("-------------------------");
	}
	
	public static void main(String[] args) {
		ObjectDemo_Fooditem item1=new ObjectDemo_Fooditem();
		item1.name="burger";
		item1.price=143.34;
		item1.category="ff";
		
		ObjectDemo_Fooditem item2=new ObjectDemo_Fooditem();
		item2.name="panneerrrr pizza nd burger";
		item2.price=890.34;
		item2.category="italian";
		
		ObjectDemo_Fooditem item3=new ObjectDemo_Fooditem();
		item3.name="fries";
		item3.price=103.34;
		item3.category="fastfood";
		
		item1.displayDetails();
	    item2.displayDetails();
	    item3.displayDetails();
				
		

	}

}
