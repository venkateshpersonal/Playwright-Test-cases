package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AdvanceTc {

	
//	@Test
//	public void main()
	
	public static void main(String[] args) {
		
	
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://qa.ifaclick.com/login");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("venkatesh.prasad@techcanopy.com");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("Manuvenky7#");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']"))).click();
		
		//fetching the count and asserting of pending risk assess
		
		String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[text()='Pending']//following::div[3])[1]"))).getText();
		
		String ExpectedText="48";
		
		Assert.assertEquals(actualText, ExpectedText, "count do not match");
		
		//Assert.assertEquals(i, false)
		
		
	}
	}
}


//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Pending']"))).click();
