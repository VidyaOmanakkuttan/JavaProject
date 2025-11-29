package oops;


public class Encapsulationpgm 
{

	public static void main(String[] args)
	{
		Encap obj = new Encap();
		obj.setName("vidya");    //set name as vidya
		System.out.println(obj.getName());     //printing name
		obj.setDesignation("tester");
		System.out.println(obj.getDesignation());

	}

}
class Encap
{
	private String name;
	private String designation;
	//create getter and setter:  right click-source-generate getters and setters
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
}
