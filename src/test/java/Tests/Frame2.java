package Tests;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frame2 {
	
	@Test
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://demo.automationtesting.in/Frames.html");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		//frame within a frame
		
		driver.findElementByXPath("//a[text()='Iframe with in an Iframe']").click();
		
		driver.switchTo().frame(1);
		
		driver.findElementByXPath("//input[@type='text']").sendKeys("passed");

}
}