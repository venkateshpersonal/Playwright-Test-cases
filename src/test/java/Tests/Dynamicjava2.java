package Tests;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dynamicjava2 {

	
@Test
	
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://practice.expandtesting.com/tables");
		

		
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,500);");
		
		
		//fetching the dynamic values from single row
		
		WebElement row = driver.findElementByXPath("//*[text()='Smith']/parent::tr");
		
		List<WebElement> allCells = row.findElements(By.tagName("td"));
		
		
		
		for(WebElement x:allCells )
			
		{
			
			String allSmithData = x.getText();
			
			
			
			
			System.out.println(allSmithData);
		}
		
		
		
		
		
		
		
		
	}
	
	
}
