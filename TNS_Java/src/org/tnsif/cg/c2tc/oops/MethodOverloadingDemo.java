package org.tnsif.cg.c2tc.oops;

class ShopBill{
	double calculateBill(double price)
	{
		return price;
	}
	double calucalateBill(double price,int quantity)
	{
		return price* quantity;
	}
	double calucalateBill(double price,int quantity,double discountPercent)
	{
		double total=price*quantity;
		return total-(total-discountPercent/100);

	}
}

public class MethodOverloadingDemo {

	public static void main(String[] args) {
		ShopBill shopbill=new ShopBill();
		System.out.println("Single item bill :" + shopbill.calculateBill(10));
		System.out.println("Bill for 3 items :" + shopbill.calucalateBill(100, 3));
		System.out.println("bill with 10% discount:" + shopbill.calucalateBill(100, 5, 3));
	
	}

}
