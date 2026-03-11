package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC1 {
	
	@Test
	
	public void Login() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		//Assert count 
		
		
		//login feature
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
		
		driver.findElementById("password").sendKeys("Manuvenky7#");
		
		driver.findElementByXPath("//button[@type='submit']").click();
		
		
		String actualTitle = driver.getTitle().trim();
		
		System.out.println(actualTitle);
		
		
		Thread.sleep(2000);

		
//		Actions act=new Actions(driver);
//		
//		act.contextClick(driver.findElementByXPath("//div[text()='Prospect mark']")).perform();
		
		
		//assert cold lead
		
		WebElement coldLeadCount = driver.findElement(By.xpath("//div[@class='rounded-lg text-card-foreground border-2 border-[#3B82F6] bg-white overflow-hidden shadow-lg hover:shadow-xl transition-shadow duration-200']//div[@class='p-6 pt-0']"));
		
		String count = coldLeadCount.getText();
		
		System.out.println(count+"count");
		
		
		//Assert.assertEquals(count, "19", "wrong code");
		
		//Assert.assertTrue(false, count)
		
		
		
		String actualText = driver.findElementByXPath("(//div[text()='Prospect mark']//following::div[2]/div)[1]").getText();
		
		System.out.println(actualText+"actual prospect count");
		
		
		Assert.assertEquals(actualText, "111", "prospect count do not match");
	}

}
