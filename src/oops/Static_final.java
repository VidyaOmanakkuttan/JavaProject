package oops;
class SchoolDetails
{
	final String schoolname="luminar";       //fixed string
	static String department="english";      //can be altered
}

public class Static_final
{

	public static void main(String[] args)
	{
		/// static keyword doesn't need object creation
	System.out.println(SchoolDetails.department);
	System.out.println(SchoolDetails.department="malayalam");
	System.out.println(SchoolDetails.department);
	
	////object is created for final keyword
	SchoolDetails obj=new SchoolDetails();
	System.out.println(obj.schoolname);
	//System.out.println(obj.schoolname="abc");           //once created, no alteration possible
	}

}
