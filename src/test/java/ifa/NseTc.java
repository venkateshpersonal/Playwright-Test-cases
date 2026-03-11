package ifa;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NseTc {
	
	
	@Test
	
	public void main() throws InterruptedException, IOException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.nseindia.com/");
		
		driver.findElementByXPath("//button[@aria-label='Close']").click();
		
		
		driver.switchTo().activeElement().sendKeys(Keys.PAGE_DOWN,Keys.PAGE_DOWN);
		
		driver.findElementByXPath("//div[text()='Most Active Calls']").click();
		
		
		Thread.sleep(3000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dst = new File("NSEshot.png");
		
		
		FileHandler.copy(src, dst);
		
		
		
		
		
		
		Thread.sleep(3000);
		
		
		driver.close();
		
		
	}

}
