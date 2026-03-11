package Work_Order_Test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TcM1 {
	
	
	@Test
	
	public void main()
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElementByXPath("//input[@name='username']").sendKeys("Admin");
		driver.findElementByXPath("//input[@name='password']").sendKeys("admin123");
		
		driver.findElementByXPath("//button[text()=' Login ']").click();
		
		
	}

}
