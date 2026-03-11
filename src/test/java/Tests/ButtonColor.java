package Tests;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ButtonColor {
	

	@Test
	
	public void Login() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		
		//login feature
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
		
		driver.findElementById("password").sendKeys("Manuvenky7#");
		
		WebElement button = driver.findElement(By.xpath("//button[text()='Login']"));
		
		String color = button.getCssValue("background-color");
		
		
		System.out.println("Button color is:"+color);
		
}}
