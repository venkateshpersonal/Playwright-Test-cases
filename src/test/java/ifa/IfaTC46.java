package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.awt.Desktop.Action;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC46 {
	
	
	
	@Test
	public void DashboardRiskAssess()
	{
		WebDriverManager.firefoxdriver().setup();
		 FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		 
		 driver.get("https://qa.ifaclick.com/login");
			driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

			driver.findElementById("password").sendKeys("Manuvenky7#");

			driver.findElementByXPath("//button[@type='submit']").click();
			
			//Risk Assessment-Total
			
			WebElement Total_Asses = driver.findElementByXPath("//div[contains(text(),'Total Assessments')]");
			
			
//			Action act=new Actions(driver);
//			
//			act.mov
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			
			js.executeScript("window.scrollTo(0, document.body.scrollHeight)");


		 
		 

		
	}
	
	

}
