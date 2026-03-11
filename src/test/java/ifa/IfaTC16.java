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

public class IfaTC16 {
	
	
	
	@Test

	public void task_Under_Lead() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();


        //selecting test lead 7
       

        driver.findElementByXPath("//span[text()='Leads']").click();
        
        
        driver.findElementByXPath("//input[@placeholder='Search leads...']").sendKeys("test lead 7");
        
        
        driver.findElementByXPath("//div[@class='flex items-center gap-3']").click();
        
        
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
        
        //task under lead
        
        driver.findElementByXPath("//button[@id='radix-:r1ln:-trigger-tasks']").click();
        
        
        
        Thread.sleep(5000);
        driver.close();
}
}