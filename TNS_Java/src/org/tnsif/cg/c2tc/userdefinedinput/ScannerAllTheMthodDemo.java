package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;

public class ScannerAllTheMthodDemo {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the student name");
		String name=scan.nextLine();
		
		System.out.println("Enter the age");
		int age=scan.nextInt();
		
		System.out.println("enter the height");
		float height=scan.nextFloat();
		
		System.out.println("Are you a Student");
		boolean is_Student=scan.nextBoolean();
		
		System.out.println("Enter the Adhaaar number");
		long aadhar=scan.nextLong();
		 scan.nextLine();
		
		System.out.println("Enter the Favourite Teacher");
		String teacher=scan.nextLine();
		
		System.out.println("Enter your Hobby");
		String hobby=scan.nextLine();
		
		System.out.println("Enter the daily reading time is a minutes");
		byte readingTime=scan.nextByte();
		
		System.out.println("Enter your CGPA: ");
		double cgpa=scan.nextDouble();
		
		System.out.println("Enter no of siblings");
		short noofsib=scan.nextShort();
		
		System.out.println("Student information");
		System.out.println("Name  :"+name);
		System.out.println("Age  :"+age);
		System.out.println("Height  :"+height);
		System.out.println("isstudent  :"+is_Student);
		System.out.println("aadhar  :"+aadhar);
		System.out.println("Favorite Teacher :"+teacher);
		System.out.println("Hobby :"+hobby);
		System.out.println("Reading time :"+readingTime);
		System.out.println("cgpa  :"+cgpa);
		System.out.println("Siblings :"+noofsib);

		
	}

}
