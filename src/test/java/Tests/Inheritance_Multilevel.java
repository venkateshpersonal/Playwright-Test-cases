package Tests;





class Fath 
{
	public void genes()
	{
		System.out.println("swimming");

	}
}

class Son1 extends Fath
{

	public void genes()
	{
		System.out.println("skating");
		super.genes();

	}

}

class Son2 extends Fath
{
	
	public void genes()
	{
		
		System.out.println("cricketing");
	}
}

public class Inheritance_Multilevel {

	public static void main(String[] args) {

		Son2 son2 = new Son2();
		
		son2.genes();


	}
}
