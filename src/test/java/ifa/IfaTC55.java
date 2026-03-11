package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC55 {
	
	
	
@Test
	
	public void Mute_Unmute_Settings() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		//Settings Customization

		driver.findElementByXPath("//span[text()='Settings']").click();
		
		driver.findElementByXPath("//span[text()='Customization']").click();

		
		driver.findElementByXPath("//button[contains(text(),'Mute')]").click();
		
		
		
		
         //WebElement Mute_Toast = driver.findElementByXPath("//div[text()='Organization reminders muted']");
         
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement toastMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
             By.xpath("//div[text()='Organization reminders muted']")
         ));
         
        String ToastMsg = toastMessage.getText();
        
        System.out.println(ToastMsg);
 		
 		
		
		Thread.sleep(2000);
		
		driver.findElementByXPath("//button[contains(text(),'Unmute')]").click();

		Thread.sleep(2000);
         driver.close();
		
		
	}
}
