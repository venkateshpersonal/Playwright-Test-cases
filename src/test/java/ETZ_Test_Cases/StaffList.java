package ETZ_Test_Cases;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaffList {

	
	@Test
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://develop.d3cdcbz94n7vq0.amplifyapp.com/");
		
		driver.findElementByXPath("//input[@type='email']").sendKeys("vinay.ms@techcanopy.com");
		
		driver.findElementByXPath("//input[@type='password']").sendKeys("Admin@1234");
		
		driver.findElementByXPath("//button[@type='submit']").click();
		
		//staff
		driver.findElementByXPath("//span[text()='Staff']").click();
	}
}
