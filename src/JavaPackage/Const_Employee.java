package JavaPackage;

class HCLEmployee 
{
private int empId;
private String empName;
private int empSalary;
private String empAddress;
private String compName;

public HCLEmployee(int empId, String empName, int empSalary, String empAddress,String compName)
{
	this.empId = empId;
	this.empName = empName;
	this.empSalary = empSalary;
	this.empAddress = empAddress;
	this.compName = compName;
	System.out.println("HCL Employee Detail:- ");
}

public void print()
{
	System.out.println("Id is: "+this.empId);
	System.out.println("Name is: "+this.empName);
	System.out.println("Salary is: "+this.empSalary);
	System.out.println("Address is: "+this.empAddress);
	System.out.println("compName is: "+this.compName);
	System.out.println();
}
}

public class Const_Employee
{
	public static void main(String[]args)
	{
		HCLEmployee Rohit;
		Rohit=new HCLEmployee(101, "Guest", 45000, "Noida", "HCL");
		Rohit.print();
		
		HCLEmployee Vivek;
		Vivek=new HCLEmployee(102, "Guest", 47000, "Noida", "HCL");
		Vivek.print();
		
		HCLEmployee Amit;
		Amit=new HCLEmployee(103, "Guest", 52000, "Delhi", "HCL");
		Amit.print();
	}
}
