package Work_Order_Test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tc41 {
	
	@Test
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://www.amazon.in/");
		
		driver.findElementByXPath("//a[text()='Mobiles']").click();
		
		
		
		
		driver.findElementByXPath("//img[@alt='Iphone 17 pro max']").click();
	}

}
