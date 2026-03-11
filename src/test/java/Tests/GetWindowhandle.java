package Tests;

import org.testng.annotations.Test;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetWindowhandle {

	
	
	@Test
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://demo.automationtesting.in/Windows.html");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		//Parent ID
		
		String ParentID = driver.getWindowHandle();
		
		System.out.println(ParentID);
		
		
		
		Thread.sleep(2000);
	
		driver.close();
	
	
}
}