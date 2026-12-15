package org.tnsif.cg.c2tc.oops;

class Employee3
{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	
	//Default const
	Employee3()
	{
	}
	
	//constructor wit 2 para
	Employee3(int employeeId,String employeeName)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	}
	//constructor wit 3 para
	Employee3(int employeeId,String employeeName,String department)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	    this.department=department;
				
	}
	
	
	
	
	//constructor wit 4 para
	Employee3(int employeeId,String employeeName,String department,double salary)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		this.salary=salary;
	}
	 
	void displayDetails()
	{
		System.out.println("EmployeeId: "+employeeId);
		System.out.println("EmployeeName: "+employeeName);
		System.out.println("Department :"+department);
		System.out.println("Salary: "+salary);
		System.out.println("----------");
	}
}

public class ContructorOverloadingDemo {

	public static void main(String[] args) {
		
        Employee3 emp1=new Employee3();
		
		Employee3 emp2=new Employee3(101,"Lokesh","Sales");
		
		Employee3 emp3=new Employee3(102,"Hema");
		
		Employee3 emp4=new Employee3(103,"Sushma","HR",34000.0);
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
		
		

	}

}
