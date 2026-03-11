package ifa;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AllTheLinks {
	
	
	@Test
	public void main() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElement(By.id("email")).sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElement(By.id("password")).sendKeys("Manuvenky7#");

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		//Generating the analytic report
		
		
		driver.findElement(By.xpath("//span[text()='Analytics & Reports']")).click();
		
		
		//To get all links
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		
		int count=allLinks.size();
		
		
		
		
		System.out.println(count);
		
		//to get the text
		
		for(WebElement link :allLinks)
		{
			
			String attribute = link.getAttribute("href");
			
			System.out.println(attribute);
			
			
		}
		
		
		Thread.sleep(3000);
	}

}
