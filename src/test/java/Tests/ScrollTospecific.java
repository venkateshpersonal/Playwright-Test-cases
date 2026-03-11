package Tests;

import org.testng.annotations.Test;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollTospecific {
	
	
	@Test

	public void Laad_MOM() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		
		//scroll to specific
		
		WebElement element = driver.findElementByXPath("//div[text()='Pending Tasks']");
		
		
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);",element);   //arguments[0]----element I passed
		
		WebDriverWait  wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Pending Tasks']"))).click();
		
		
		
	}

}
