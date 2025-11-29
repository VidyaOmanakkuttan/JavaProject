package oops;

public class Employee
{

	int empid;
	String empname;
	String designation;
	int department;
	
	public void display()
	{
		System.out.println(empid);
		System.out.println(empname);
		System.out.println(designation);
		System.out.println(department);
		
	}
	
	public static void main(String[] args)
	{
		Employee emp=new Employee();
		emp.empid = 100;
		emp.empname = "vidya";
		emp.designation="tester";
		emp.department=1;
		emp.display();
	}
	
	
	
	
	
	
	
}
