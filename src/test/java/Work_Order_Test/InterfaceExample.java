package Work_Order_Test;


interface Animals

{
	
	void eat();
}


class Bats implements Animals
{
	
	public void eat()
	
	{
		
		System.out.println("eaating");
	}
	

}


public class InterfaceExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Animals	a=new Bats();
	
	a.eat();

	}

}
