package oops;

interface SmartTV_remote
{
	public void LGSmart();
	public void SamsungSmart();
}

interface TV_remote extends  SmartTV_remote
{
	public void blackremote();
	public void LGrempte();
}

class TV implements SmartTV_remote
{

	@Override
	public void LGSmart() {
		System.out.println("LG smart remote");
		
	}

	@Override
	public void SamsungSmart() {
		
		System.out.println("Samsung smart remote");
	}
	
}



public class InterfacePgm2 {

	public static void main(String[] args) {
	TV ob1=new TV();
	ob1.LGSmart();
	ob1.SamsungSmart();
	
	

	}

}
