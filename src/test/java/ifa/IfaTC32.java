package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC32 {
	
	
@Test
	
	public void Dashboarad_Tag1() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
			
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		//dashboard 1st tag
		
		driver.findElementByXPath("//div[@class='tracking-tight text-sm font-medium text-[#0047AB] flex items-center justify-between'][normalize-space()='Open']").click();
				
		Thread.sleep(2000);
		
		driver.close();
	}

}
