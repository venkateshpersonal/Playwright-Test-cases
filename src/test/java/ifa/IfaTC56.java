package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC56 {
	
	@Test
	public void Register() throws InterruptedException 
	
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/");
		

		driver.findElementByXPath("//button[text()='Register']").click();
		
		
		driver.findElementById("firstName").sendKeys("New 1");
		
		driver.findElementById("lastName").sendKeys("Auto Organization");
		
		
		
		driver.findElementById("email").sendKeys("venkateshprasaddr@gmail.com");
		
		
		
		driver.findElementById("orgName").sendKeys("new1_Auto_Organization");
		
		driver.findElementByXPath("//button[text()='Create Account']").click();

		
		driver.findElementByXPath("//button[text()='I Agree']").click();
		
		Thread.sleep(8000);

		
		driver.close();
		
	}

}
