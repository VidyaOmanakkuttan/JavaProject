package assignment;

interface Principal
{
	public void resign();
	public void rejoin();
	
	
}

class Student
{
	public void marks()
	{
		System.out.println("Marks of students");
	}
	public void showdetails()
	{
		System.out.println("Student details");
	}
}
class Teacher extends Student implements Principal
{
	public void Department()
	{
		System.out.println("Department");
	}

	@Override
	public void resign() {
		System.out.println("Resignation letter");
		
	}

	@Override
	public void rejoin() {
		System.out.println("Notification");
		
	}
}


public class Studentquestion {


	public static void main(String[] args)
	{
		Teacher obj=new Teacher();
		obj.marks();
		obj.showdetails();
		obj.resign();
		obj.rejoin();

	}

}
