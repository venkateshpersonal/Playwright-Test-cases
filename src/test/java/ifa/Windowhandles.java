package ifa;

import java.util.Set;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhandles {
	
	@Test
	public void main()
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		//get  Window handle(to get windiw ids)
		
		Set<String> allIds = driver.getWindowHandles();
		
		
		int count = allIds.size();
		
		System.out.println(count);
		
		
		for(String ids: allIds)
		{
			
			System.out.println(ids);
		}
		
	}

}
