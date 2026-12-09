package org.tnsif.cg.c2tc.javabasics;

public class Variabledemo {
	int price=488;
	
	void print()
	{
		String msg="thanks for coming";
		System.out.println(msg);
				
	}
	static String msg="wlcm to capgemini";
	
	public static void main(String[] args) {
		Variabledemo obj=new Variabledemo();
		System.out.println(obj.price);
		System.out.println(obj.msg);
		obj.print();

	}

}
