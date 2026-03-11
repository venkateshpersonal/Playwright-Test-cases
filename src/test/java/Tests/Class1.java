package Tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1 {
	
	
	
	
	@Test
	
	public void main() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		String AT = driver.getTitle();
		
		driver.findElementByXPath("//input[@type='text']").sendKeys("men kurthas");
		
		//driver.findElementByXPath("//button[@type)='submit']").click();
		Thread.sleep(3000);
		
		String ET="random title";
		
		
		AssertJUnit.assertEquals(AT, ET, "do not match");
		//driver.close();
		
		
	}

}
