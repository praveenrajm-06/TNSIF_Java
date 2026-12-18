package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=20;
		if (age<18)
		{throw new ArithmeticException("yor are not eligible");
		}
		else
		{System.out.println("You are eligible");
		}

	}

}
