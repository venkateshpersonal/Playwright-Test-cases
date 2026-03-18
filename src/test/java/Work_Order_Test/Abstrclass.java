package Work_Order_Test;


abstract class Animalss

{
	abstract void eat();
	
	void fly()
	{
		
		System.out.println("flying");
	}
	
	
}

class Batss extends Animalss
{
	
	public void eat()
	{
		
		System.out.println("eating");
	}
	
	public void fly()
	{
		System.out.println("flying");
	}
}


public class Abstrclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Animalss	a=new Batss();
	
	a.fly();

	}

}
