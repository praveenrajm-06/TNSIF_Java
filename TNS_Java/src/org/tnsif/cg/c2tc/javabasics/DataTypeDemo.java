package org.tnsif.cg.c2tc.javabasics;

public class DataTypeDemo {

	public static void main(String[] args) {
		//primitive data types
		int orderId=101;
		double price=299.99;
		boolean isDelivered=false;
		char rating='A';
		float Deliverdistance=5.3f;
		long deliveryBoyMobile=987456321L;
		byte deliverTime=45;
		short retuarantID=12;
		
		//non primitive
		String customername="Anjanli";
		String[] fooditems= {"Burger","fries"};
		
		System.out.println("order Summary");
		System.out.println("customername:"+customername);
		System.out.println("orderId:"+orderId);
		System.out.println("price:"+price);
		System.out.println("isDelivered:"+isDelivered);
		System.out.println("rating:"+rating);
		System.out.println("Deliverdistance:"+Deliverdistance);
		System.out.println("deliveryBoyMobile:"+deliveryBoyMobile);
		System.out.println("deliverTime:"+deliverTime);
		System.out.println("retuarantID:"+retuarantID);
		System.out.println("fooditems:");
		for(String item:fooditems)
		{
			System.out.println("-"+item);
		}
	}

}
