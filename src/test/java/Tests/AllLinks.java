package Tests;

import org.testng.annotations.Test;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import groovyjarjarantlr4.v4.codegen.model.Action;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AllLinks {

	
	@Test
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://www.flipkart.com/");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		
		driver.findElementByXPath("//input[@type='text']").sendKeys("men kurthas");		

		driver.findElementByXPath("//button[@type='submit']").click();
	
		Thread.sleep(3000);
		
		
		List<WebElement> allLinks = driver.findElementsByTagName("a");
		
		
		int count=allLinks.size();
		
		System.out.println("Total links count:"+ count);
		
//		for(WebElement x:allLinks)
//			
//		{
//			
//			String alltexts = x.getText();
//			
//			System.out.println(alltexts);
//		}
//		
		
		
		//scrolling to the item and click on it
		Actions act = new Actions(driver);
		
		
		   WebElement kurtha = driver.findElementByXPath("//a[text()='Men Embroidered, Checkered Viscose Rayon Straight Kurta']");
		   
		   JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 500);");
		
		act.moveToElement(kurtha).click().build().perform();
		
		//Thread.sleep(3000);
		driver.close();
		
		
		
	}
	
	
}
