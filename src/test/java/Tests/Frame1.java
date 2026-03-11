package Tests;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frame1 {
	
	@Test
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://demo.automationtesting.in/Frames.html");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		//to handle the frame, selenium needs to switch to that frame --so i used id of iframe tag and send the data
		
		
		WebElement frameElement = driver.findElementById("singleframe");
		
		driver.switchTo().frame(frameElement);
		
		driver.findElementByXPath("//input[@type='text']").sendKeys("1234re");
		
		driver.switchTo().defaultContent();
	

}
	
	
}
