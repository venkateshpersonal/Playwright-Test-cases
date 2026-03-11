package Tests;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicFullRowData {
	
	
	
@Test
	
	public void main() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://www.nseindia.com/market-data/all-upcoming-issues-ipo");
		
		Thread.sleep(3000);
		
		
		//{{basically when I wanted to fetch all rows, if i write the xpath I won't get 1 in 1(still i have to use this xpath)
		
		List<WebElement> allRowsForRowdata = driver.findElementsByXPath("//table//tbody//tr[2]");
		
	
		
		
		for(WebElement x:allRowsForRowdata)
			
		{
			String datas = x.getText();
			
			System.out.println(datas);
			
		}
	}

}
