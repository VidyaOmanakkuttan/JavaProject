package oops;

class person
{
	String name;
	int age;
}
class student extends person
{
	int student_Id;
	public void display_students()
	{
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("Student Id: "+student_Id);
	}
}

public class PersonPgm {

	public static void main(String[] args) 
	{
		student ob=new student();
		ob.name="vidya";
		ob.age=16;
		ob.student_Id=100;
		ob.display_students();
		System.out.println();
		System.out.println();
		
		ob.name="rakesh";
		ob.age=17;
		ob.student_Id=201;
		ob.display_students();
		System.out.println();
		System.out.println();
		

	}

}
