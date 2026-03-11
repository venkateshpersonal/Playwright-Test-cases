package Work_Order_Test;

public class Students 
{

	private String name="abhi";

	public String getName()
	{
		return name;
	}


	public void setName(String name)
	{
		this.name=name;

	}
}

class Main
{
	public static void main(String[] args) {
		{

			Students st = new Students();

			st.setName("Rajath");

			System.out.println(st.getName());

		}
	}}
