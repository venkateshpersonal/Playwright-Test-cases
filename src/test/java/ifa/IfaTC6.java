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

import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;



import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC6 {
	
	@Test

	public void Lead_Creation() throws InterruptedException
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
        
        
        //creation of lead
        
        driver.findElementByXPath("//button[text()=' Add Lead']").click();
        
        
        driver.findElementById("name").sendKeys("Automation lead 1401");
        driver.findElementById("email").sendKeys("Automationlead1401@gmail.com");
        //driver.findElementById("phone").sendKeys("9857897888");
        
        
        //selecting lead source as website
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
        
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN); 
        
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        
        driver.findElementByXPath("//button[@type='submit']").click();
        
        
        
        Thread.sleep(4000);
        
        driver.close();
        
        
        

        
        }

}
