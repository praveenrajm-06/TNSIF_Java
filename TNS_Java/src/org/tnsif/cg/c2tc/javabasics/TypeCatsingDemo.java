package org.tnsif.cg.c2tc.javabasics;

public class TypeCatsingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Implicit Casting
		
		//shopping cart
		
		int quantity=3;
		double pricePerItem=99.46;
		double totalPrice=quantity*pricePerItem;  //int-> Double
		
		//Explicit Casting
		
		double discount=10.776;
		int roundedDiscount= (int)discount;
		
		double finalAmount= totalPrice-roundedDiscount;
		
		
		System.out.println("online shopping summary");
		System.out.println("Items Bought"+quantity);
		System.out.println("price per item"+pricePerItem);
		System.out.println("total price"+totalPrice);
		System.out.println("Discount"+discount);
		System.out.println("Rounded discount:"+roundedDiscount);
		System.out.println("Final Amount:"+finalAmount);
				

	}

}
