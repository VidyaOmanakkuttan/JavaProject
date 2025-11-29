package oops; //interface pgm 1

interface BasicAnimalss
{
	public void eat();
	public void sleep();
}

class monkey1
{
	public void jump()
	{
		System.out.println("monkey jumps");
	}
	public void bite()
	{
		System.out.println("monkey will bite");
	}
	
}


class human1 extends monkey1 implements BasicAnimalss
{
	public void speak()
	{
		System.out.println("human speak");
	}

	@Override
	public void eat() {
		System.out.println("both eats");
		
	}

	@Override
	public void sleep() {
		System.out.println("both sleeps");
		
	}
}







public class MonkeyPgm {

	public static void main(String[] args) {
		human1 ob =new human1();
		ob.jump();
		ob.speak();
		ob.bite();
		ob.eat();
		ob.sleep();
		

	}

}
