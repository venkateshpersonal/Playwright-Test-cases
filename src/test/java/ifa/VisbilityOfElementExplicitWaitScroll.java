package ifa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VisbilityOfElementExplicitWaitScroll {
	
	
	
	@Test
	public void main()
	
	{
	
	WebDriverManager.firefoxdriver().setup();
	 FirefoxDriver driver = new FirefoxDriver();

	driver.manage().window().maximize();
	driver.get("https://qa.ifaclick.com/leads");

	driver.findElement(By.id("email")).sendKeys("venkatesh.prasad@techcanopy.com");
	driver.findElement(By.id("password")).sendKeys("Manuvenky7#");
	driver.findElement(By.xpath("//button[@type='submit']")).click();

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(
	    By.xpath("//div[contains(text(),'Total Assessments')]")
	));

	driver.findElement(By.xpath("//div[contains(text(),'Total Assessments')]/following::div[1]")).click();
	

}
}