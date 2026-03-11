package Tests;




class jellybean

{
	public void camera()
	{
		System.out.println("Back camera");
	}
}

class Kitkat extends jellybean
{
	public void camera()
	{
		System.out.println("front camera");
		super.camera();
	}
}

class Marshmellow extends Kitkat
{
	public void camera()
	{
		System.out.println("HD camera");
		
		//super keyword should be written for subclass
		super.camera();
	}
}


public class Inheritance_Hierarchical {
	
	public static void main(String[] args) {
		
		Marshmellow Marsh = new Marshmellow();
		
		Marsh.camera();
	}

}
