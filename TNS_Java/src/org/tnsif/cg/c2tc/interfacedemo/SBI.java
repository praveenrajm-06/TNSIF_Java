package org.tnsif.cg.c2tc.interfacedemo;

public class SBI implements Bank 
{
	double balance=50000;
	
	
	
	@Override
	public void deposit(double amount) {
		balance=balance+amount;
		System.out.println("SBI :deposit" + amount +"balance:" +balance);
		
	}

	@Override
	public void withdraw(double amount) {
		balance=balance-amount;
		System.out.println("SBI :withdraw" + amount +"balance:" +balance);
		
		
	}

	@Override
	public double getIntrestRate() {
		// TODO Auto-generated method stub
		return 4.0;
		

	}

}
