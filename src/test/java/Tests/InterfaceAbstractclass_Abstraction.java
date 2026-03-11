package Tests;



abstract class Animalss

{
	//abstract method (no body)
	abstract void eat();

	//concrete method (with body)
	void sleep()
	{
		System.out.println("animals are sleeping");
	}
}

class Dogs extends Animalss
{
	public void eat()
	{

		System.out.println("Dog is eating");
	}

}

public class InterfaceAbstractclass_Abstraction 
{
	public static void main(String[]args)
	{

		Animalss a=new Dogs();//Abstraction: reference type is abstract class
		a.eat();

	}

}
