package ETZ_Test_Cases;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	
	@Test
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://develop.d3cdcbz94n7vq0.amplifyapp.com/");
		
		driver.findElementByXPath("//input[@type='email']").sendKeys("vinay.ms@techcanopy.com");
		
		driver.findElementByXPath("//input[@type='password']").sendKeys("Admin@1234");
		
		driver.findElementByXPath("//button[@type='submit']").click();
		
		String Actual_Title = driver.getTitle();
		
		System.out.println(Actual_Title);
		
		String Expected_Title="Eatozone";
		
	Assert.assertEquals(Actual_Title,Expected_Title,"Do Not match");
		
		
	}

}
