package priorityTcs;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tc3 {

	

	@Test
public static void main() throws InterruptedException
	
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("i phone 16");
		
		
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        
        
     //   driver.findElementByXPath("//a[text()='Login']").click();
        
        
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      
      
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Login']"))).click();
        
        
        
	}
}
