package priorityTcs;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tc4 {
	
	@Test
	public static void main() throws InterruptedException
		
		{
			
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			
			driver.manage().window().maximize();
			
			driver.get("https://www.flipkart.com/");
			
			
			
			
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("i phone 16");
			
			
	        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
	        
	        
	        
	        Actions act = new Actions(driver);
	        
	        JavascriptExecutor js = (JavascriptExecutor )driver;
	        
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        
	        
	        act.sendKeys(Keys.PAGE_DOWN,Keys.PAGE_DOWN).perform();
	        

	
	        
	        Thread.sleep(4000);
	        
	        driver.close();
		}
}
