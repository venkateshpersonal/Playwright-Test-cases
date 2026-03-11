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

public class IfaTC26 {
	
	
	@Test

	public void TaskPriorityLow() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();


        //Tasks priority--low
       

        driver.findElementByXPath("//span[text()='Tasks']").click();
        
        
         //Filtering Lead tags(high, medium and low)
        
        
        Thread.sleep(2000);
        
        driver.findElementByXPath("//span[normalize-space()='Task Priority']").click();
        
        driver.findElementByXPath("//div[text()='Low']").click();
        
        
//        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
//        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN);
        
        Thread.sleep(2000);
        
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        
        
        
        
        
        
        
        
        Thread.sleep(5000);
        driver.close();
        
        
        

}
}