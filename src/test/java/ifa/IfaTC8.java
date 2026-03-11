package ifa;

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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC8 {
	
	
	@Test
	public void Sales_Pipeline() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		driver.findElementByXPath("//span[text()='Leads']").click();
		
		//Pushing the sales pipeline stage status
		
		
		Thread.sleep(2000);
				
		
        driver.findElementByXPath("//input[@placeholder='Search leads...']").sendKeys("test lead 2");

		
        driver.findElementByXPath("//p[normalize-space()='Test lead 2']").click();
        
        
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
		
		Thread.sleep(2000);
		
		driver.findElementByXPath("//button[text()='Move to Next']").click();
		
		
		Thread.sleep(2000);

		
		
		driver.close();
		
		

		


		
		
		
		
		
	
	}

}
