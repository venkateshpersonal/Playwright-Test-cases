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
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC18 {
	
	@Test

	public void Meeting_Lead() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		
		//Meeting from individual lead
		
		
		driver.findElementByXPath("//span[text()='Leads']").click();

		
		
		Thread.sleep(2000);
				
		
        driver.findElementByXPath("//input[@placeholder='Search leads...']").sendKeys("test lead 2");

		
        driver.findElementByXPath("//p[normalize-space()='Test lead 2']").click();
        
        
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
        
        driver.findElementByXPath("//button[text()='Meetings']").click();
        
        
        
        Thread.sleep(2000);
        
        driver.close();


        
        
	
	

}
}
