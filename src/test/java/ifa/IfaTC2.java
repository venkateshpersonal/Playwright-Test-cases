package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC2 {
	
	@Test
	
	public void AnalyTicsReportsClick()
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
		
		driver.findElementById("password").sendKeys("Manuvenky7#");
		
		driver.findElementByXPath("//button[@type='submit']").click();
		
		//Analytics and reports
		
		driver.findElementByXPath("//span[text()='Analytics & Reports']").click();
		
		
		
		
		driver.close();

	
	}
}
