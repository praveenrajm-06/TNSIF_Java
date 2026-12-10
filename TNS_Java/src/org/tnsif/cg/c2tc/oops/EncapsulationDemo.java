package org.tnsif.cg.c2tc.oops;



class Employee1 {
	
	private String name;
	private int ID;
	private int salary;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	
	public void setID(int iD) {
		ID = iD;
	}

	
	public int getID() {
		return ID;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	
	public int getSalary() {
		return salary;
	}

	
public class EncapsulationDemo{
	public static void main(String[] args) {
		Employee1 emp=new Employee1();
		emp.setName("Praveen");
		emp.setID(139);
		emp.setSalary(60000);
		
		System.out.println("Employee id: "+emp.getID());
		System.out.println("Employee Name:"+emp.getName());
		System.out.println("Employee Salary: "+emp.getSalary());
	}
		 

	}

}
