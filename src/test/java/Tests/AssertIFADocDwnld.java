package Tests;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssertIFADocDwnld {
	
	
	
	@Test

	public void Document_Download() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElementByXPath("//span[normalize-space()='Documents']").click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[2]/div[1]/main[1]/div[1]/div[3]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[8]/div[1]/button[1]"))).click();
		
		String actualText = driver.findElementByXPath("(//span[text()='Download finished'])[1]").getText();
		
		String expectedText="The document \"demo.xlsx\" has been downloaded.";
		
		
		Assert.assertEquals(actualText, expectedText, "do not match");

	}

}
