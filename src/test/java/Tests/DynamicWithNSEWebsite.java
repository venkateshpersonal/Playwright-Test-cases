package Tests;


import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicWithNSEWebsite {

	
@Test
	
	public void main() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.nseindia.com/market-data/live-equity-market");
		
		Thread.sleep(3000);
		
		
		//NSE website
		
		
		// We search for the text MARUTI inside the table
		// Then we go to its row (ancestor::tr)
		// Then we pick the 3rd column from that row (td[3])
		
		
		//from the html structure, I have fetched the price by using xpath by Index
		 WebElement value = driver.findElementByXPath("//a[text()='MARUTI']/ancestor::tr/td[3]");
		 
		 
		 
		    
		
		
			
			String text = value.getText();
			
			
			System.out.println(text);
			
			
			
			
			

	
	}
	
}
