package assignment;

class Class
{
	int rollNo;
	String name;
	int marks;
	
	public void Store(int rollNo,String name,int mark)
	{
		this.rollNo=rollNo;
		this.name=name;
		this.marks=mark;
	}
	public void Display()
	{
		System.out.println("Roll Number:"+rollNo);
		System.out.println("Name:"+name);
		System.out.println("Marks:"+marks);
	}
}
public class Classroom {

	public static void main(String[] args) {
	Class obj=new Class();
	obj.Store(1, "vidya", 90);
	obj.Display();
	
	}

	

}