package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class IfaTc31 {
	
	@Test


	public void Taskstatus_Completed() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();


	    //Tasks status
	   

	    driver.findElementByXPath("//span[text()='Tasks']").click();
	    
	    //Filtering Task in completed
	    
	    
	    Thread.sleep(2000);
	    
	    
	    driver.findElementByXPath("//span[normalize-space()='Task Status']").click();
	   driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
	   driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
	   
	   driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
	   driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);

	   Thread.sleep(2000);
	   
	   driver.switchTo().activeElement().sendKeys(Keys.ENTER);   

	    
	   
	    
	    
	    Thread.sleep(5000);
	    driver.close();
	    
			
	        
	}			

	
	
}
