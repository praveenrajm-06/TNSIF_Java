package org.tnsif.cg.c2tc.interfacedemo;

public class HDFC implements Bank 
{
	double balance=50000;
	
	
	
	@Override
	public void deposit(double amount) {
		balance=balance+amount;
		System.out.println("HDFC :deposit" + amount +"balance:" +balance);
		
	}

	@Override
	public void withdraw(double amount) {
		balance=balance-amount;
		System.out.println("BDFC :withdraw" + amount +"balance:" +balance);
		
		
	}

	@Override
	public double getIntrestRate() {
		
		return 3.80;
		

	}

}