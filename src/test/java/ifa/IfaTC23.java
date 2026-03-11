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

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC23 {
	
		
	
	@Test
	
	public void Tag_Customization() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
			
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		//customization
		
		driver.findElementByXPath("//span[text()='Settings']").click();
		
		driver.findElementByXPath("//span[text()='Customization']").click();
        Thread.sleep(2000);
        
        driver.close();
		
	}

}

