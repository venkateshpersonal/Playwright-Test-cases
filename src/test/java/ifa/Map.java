package ifa;

import java.util.HashMap;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Map {
	
	
	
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
		
		//Map to match linktext with url
		
		
        Map<String, String> linkMap = new HashMap<>();
		
		for(String alltextLinks: linkMap)
			
		{
			
			
		}
		
	
	}

}
