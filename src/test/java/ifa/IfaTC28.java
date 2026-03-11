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

public class IfaTC28 {
	
	
	
	@Test
	public void Lead_Tag_Filter_clearALL() throws InterruptedException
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
        
        
        Thread.sleep(2000);
        
        
        
        //Filtering Lead tags(lead, cold lead, prospect, hot lead, client, lost, hibernation)
        
        driver.findElementByXPath("//span[normalize-space()='Lead Tags']").click();
        
        
        
        
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
        
        Thread.sleep(2000);
        
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        Thread.sleep(2000);

        
        driver.findElementByXPath("//button[text()='Clear all']").click();
        
        

        
        
        
		Thread.sleep(2000);
		
		driver.close();
	}

}
