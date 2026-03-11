package Tests;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dyanmic {
	
	@Test
	
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		
		driver.get("https://www.moneycontrol.com/stocksmarketsindia/");;
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,1500);");
		
		
		
		String price = driver .findElement(By.xpath("//*[text()='Varun Beverages']/following::td[1]"))
				  .getText();

				System.out.println("Varun Beverages Price: " + price);
	}

}
