package priorityTcs;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tc2 {
	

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
        
        TakesScreenshot ts = (TakesScreenshot)driver;
        
        File src = ts.getScreenshotAs(OutputType.FILE);
        
        
       File dst = new File("images.png");
       
       
       try {
		FileHandler.copy(src, dst);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       
       
       
       
        
        
        
	}

}
