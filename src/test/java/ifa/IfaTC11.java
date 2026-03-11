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

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC11 {
	
	
	@Test
	public void Generating_Analytical_Rep() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		
		//Generating the analytic report
		
		driver.findElementByXPath("//span[text()='Analytics & Reports']").click();
		
		
		
		//selecting the dropdown as This month
		driver.findElementByXPath("//button[text()='This Week']").click();
		
		driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ARROW_DOWN);
		
		Thread.sleep(2000);
		
		driver.switchTo().activeElement().sendKeys(Keys.ENTER);
		
		
		
		//clicking on download button
		
		driver.findElementByXPath("//button[text()=' Export']").click();
		
		
		
		
		
		

		
		
		
		
		Thread.sleep(6000);
		
		driver.close();
		
		
		
		
		
		
	}



}
