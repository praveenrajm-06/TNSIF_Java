package org.tnsif.cg.c2tc.oops;

class PaymentMethod{
	void makePayment()
{
	System.out.println("Processing Payment");
}
}

class CreditCard extends PaymentMethod{
	void swipeCard() {
		System.out.println("Swipe the Card");
	}
}
class Paypal extends PaymentMethod{
	void LoginToPaypal()
	{
		System.out.println("loging in To Paypal");
	}
}

public class InstanceIOfDemo2 {

	public static void main(String[] args) {
PaymentMethod payment=new PaymentMethod();
		
		payment=new Paypal();
		
		if(payment instanceof CreditCard)
		{
			CreditCard cc=(CreditCard)payment;
			cc.swipeCard();
		}
		else if(payment instanceof Paypal)
		{
			Paypal pp=(Paypal)payment;
			pp.LoginToPaypal();
			
	}
		
	
	}

}
