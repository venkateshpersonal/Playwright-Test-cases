package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC9 {


	@Test

	public void Document_Upload() throws InterruptedException
	{
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();


		//Documents


		driver.findElementByXPath("//span[text()='Documents']").click();


		driver.findElementByXPath("//button[text()='Upload Document']").click();


		Thread.sleep(2000);


		// Upload file by giving the document path
		driver.findElement(By.id("file")).sendKeys("/home/venkatesh/Downloads/SamplePDFDoc (1).pdf");
		Thread.sleep(2000);

		//selecting the category        

		driver.findElementByXPath("//button[@id='category']").click();
		driver.switchTo().activeElement().sendKeys(Keys.ENTER);


		//selecting the document type
		driver.findElementByXPath("//button[@id='document-type']").click();

		driver.switchTo().activeElement().sendKeys(Keys.ENTER);



		//Assigned to

		driver.findElementByXPath("//input[@name='assigned-to']").sendKeys("venkatesh qa");
		

        driver.findElementByXPath("//div[text()='Venkatesh QA']").click();

		driver.findElementByXPath("//button[text()='Upload']").click();
		
		//Document uploaded successfully
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(2000));
		
		 WebElement ToastMSG = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Document uploaded successfully']")));
		 
		 String Text = ToastMSG.getText();
		 
		 System.out.println(Text);

         
		 Thread.sleep(2000);
		
        
        driver.close();














	}

}
