package GroupTestNG;

import org.testng.annotations.Test;

public class TestCase1 {
	
	@Test(groups= {"smoke"})
	public void main()
	{
		
		System.out.println("success");
	}
	
	@Test(groups= {"integration"})
	public void t2()
	{
		
		System.out.println("success I");
	}
	
	
	@Test(groups= {"regression"})
	public void t3()
	{
		
		System.out.println("success r1");
	}

	@Test(groups={"regression"})
	public void t4()
	{
		
		System.out.println("success r2");
	}

	
	@Test(groups= {"smoke"})
	public void t5()
	{
		
		System.out.println("success s3");
	}
	@Test(groups= {"smoke"})
	public void t6()
	{
		
		System.out.println("success s2");
	}

	@Test(groups= {"smoke","regression"})
	public void t7()
	{
		
		System.out.println("success SR");
	}


}
