package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC10 {
	
	
	@Test

	public void Document_Download() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		 
	        


        //Document download
       
		
		 driver.findElementByXPath("//span[text()='Documents']").click();	
	        
	        driver.findElementByXPath("//span[text()='SamplePDFDoc (1).pdf']").click();
	        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);

        driver.findElementByXPath("//span[text()='Documents']").click();	
        
        driver.findElementByXPath("//span[text()='SamplePDFDoc (1).pdf']").click();
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.ENTER);
        
        
       
        
        
        
        

		
        
        
        Thread.sleep(2000);
        
        driver.close();
        
        
        
	
	
	
	
	}
	
	

}
