package ifa;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.opera.OperaDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlipScroll {
	
	@Test
	public void main() throws InterruptedException, IOException
	
	{
		
		WebDriverManager.chromedriver().setup();
		  WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.flipkart.com/");
		
		WebElement target = driver.findElement(By.xpath("//div[text()='True Wireless']"));
		
		
		Actions act=new Actions(driver);
		
		act.click(target).perform();
		
		Thread.sleep(3000);
		
		
		
		Thread.sleep(3000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dst = new File("NSEshot.png");
		
		
		FileHandler.copy(src, dst);
		
		driver.close();
		
		
		
		
		
		
	}

}
