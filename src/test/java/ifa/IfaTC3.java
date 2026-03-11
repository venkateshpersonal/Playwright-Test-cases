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

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC3 {

	@Test

	public void Leads_Click() throws IOException, InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		//enable firefox options class to run in  headless mode
		
		
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();


        //Leads
       

        driver.findElementByXPath("//span[text()='Leads']").click();
        
       TakesScreenshot ts = (TakesScreenshot)    driver;
       
      File src = ts.getScreenshotAs(OutputType.FILE);
      
      
      File dst = new File("screenshot.png");
    		  
    		  FileHandler.copy(src, dst);
      
      Thread.sleep(2000);
       
       
        driver.close();

	}
}
