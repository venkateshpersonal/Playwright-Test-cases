package ETZ_Test_Cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Serving {
	
	
	@Test
	public void main()
	{

		WebDriverManager.firefoxdriver().setup();

		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.get("https://develop.d3cdcbz94n7vq0.amplifyapp.com/");

		driver.findElementByXPath("//input[@type='email']").sendKeys("vinay.ms@techcanopy.com");

		driver.findElementByXPath("//input[@type='password']").sendKeys("Admin@1234");

		driver.findElementByXPath("//button[@type='submit']").click();



		
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Amaravati']"))).click();
		
		

		driver.findElementByXPath("//span[text()='Dominos']").click();
		
		
		//Menu Items
		driver.findElementByXPath("//span[text()='Serving']").click();
		
		
		System.out.println(System.getenv("ETZ_USERNAME"));

		

}}
