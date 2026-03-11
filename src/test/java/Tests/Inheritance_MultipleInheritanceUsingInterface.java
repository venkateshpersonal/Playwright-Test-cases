package Tests;


interface Animal
{
	void eat();
}


interface Bird
{
  void fly();
}


class Bat implements Animal, Bird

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

 class Inheritance_MultipleInheritanceUsingInterface {

	public static void main(String[] args) {

		Bat bat = new Bat();

		bat.eat();
		bat.fly();
	}

}
