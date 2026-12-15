package org.tnsif.cg.c2tc.oops;


class Patient{
	String patientID="P102";
    String patientName="Mia ";
  
		void showBill()
		{System.out.println("patient ID:" + patientID);
		System.out.println("Name: " + patientName);}
}
class InsuredPatient extends Patient
{
	String insurenceCompany="Star Health";
	void showBill()
	{
		super.showBill();
		System.out.println("Insurence Company: "+ insurenceCompany );
	}
}

public class SuperOnMethocDemo {

	public static void main(String[] args) {
		InsuredPatient inpatient = new InsuredPatient();
		inpatient.showBill();
		

	}

}
