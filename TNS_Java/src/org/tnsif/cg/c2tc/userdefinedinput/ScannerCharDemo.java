package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the string");
		char ch=input.next().charAt(2);
		System.out.println("The first Character of the String is :" +ch);
		input.close();
		
		


	}

}
