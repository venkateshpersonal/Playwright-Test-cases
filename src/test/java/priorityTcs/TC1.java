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

public class TC1 {

	
	@Test
public static void main() throws InterruptedException
	
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		
		
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("i phone 16");
		
		
        driver.switchTo().activeElement().sendKeys(Keys.ENTER);
        
//        JavascriptExecutor js = (JavascriptExecutor)driver;
//        
//        js.executeScript("window.scrollBy(0,400)");
        
        WebElement AppleWhite = driver.findElement("//div[text()='Apple iPhone 16 (White, 128 GB)']");
        
        
          Actions act = new Actions(driver);		
          
          act.moveToElement(AppleWhite).perform();
		
		String tit = driver.getTitle();
		
		System.out.println(tit);
		
		Thread.sleep(5000);
		driver.close();
	}
}
