package Tests;

import net.bytebuddy.implementation.bind.annotation.Super;

class Father

{

	public void feature()
	{
		System.out.println("swimming");
	}
}


class Son extends Father

{
	public void feature()

	{
		System.out.println("skating");
		
		
		//super method should be placed only inside the subclass
		super.feature();//
	}
}


public class Inheritance_singleLevel {

	public static void main(String[] args) {

		Son son = new Son();

		son.feature();
		
		
		

	}

}
