package ifa;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC66 {
	
	
	@Test
	public void Recently_updated_leads() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		//Recently updated leads
        
		/// 🔹 Find all "View All" buttons
        java.util.List<WebElement> buttons = driver.findElements(By.xpath("//button[text()='View All']"));
        System.out.println("Number of 'View All' buttons found: " + buttons.size());

        if (buttons.size() >= 4) {
            WebElement target = buttons.get(3); // 4th button (index 3)

            // 🔹 Scroll the element into view
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", target);
            Thread.sleep(1000);

            // 🔹 Click using JS to avoid MoveTargetOutOfBoundsException
            js.executeScript("arguments[0].click();", target);
            System.out.println(" Successfully clicked the 4th 'View All' button!");
        } else {
            System.out.println(" Less than 4 'View All' buttons found.");
        }

        Thread.sleep(3000);
        driver.close();
    }
        
	
	
}
