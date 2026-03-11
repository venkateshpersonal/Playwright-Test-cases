package ifa;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaTC49 {
	
	
	@Test
	public void Assign_Task_To_Lead_Tasktype3_Reminder() throws InterruptedException
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.manage().window().maximize();
		
		driver.get("https://qa.ifaclick.com/login");
		driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");

		driver.findElementById("password").sendKeys("Manuvenky7#");

		driver.findElementByXPath("//button[@type='submit']").click();
		
		//Assigning Task to lead task type =reminder
	       

        driver.findElementByXPath("//span[text()='Tasks']").click();
        
        driver.findElementByXPath("//button[@class='inline-flex items-center justify-center gap-2 whitespace-nowrap rounded-md text-sm font-medium ring-offset-background transition-colors focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:pointer-events-none disabled:opacity-50 [&_svg]:pointer-events-none [&_svg]:size-4 [&_svg]:shrink-0 text-primary-foreground h-10 px-4 py-2 bg-[#0047AB] hover:bg-[#0047AB]/90']").click();
        
        driver.findElementById("task-title").sendKeys("Follow up with client 1");
        
        driver.findElementById("description").sendKeys("Notification regardingFollow up with mail");
        
        driver.switchTo().activeElement().sendKeys(Keys.TAB,Keys.TAB, Keys.TAB,"26/09/2025");
        
        driver.findElementById("task-related-to").click();
        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN,"Automation lead 700");
        
        driver.findElementByXPath("//div[text()='Automation Lead 700']").click();
        
       // driver.switchTo().activeElement().sendKeys(null)
        
        driver.findElementById("task-type").click();
        
        
        driver.findElementByXPath("//span[text()='Reminder']").click();
        
        driver.findElementByXPath("//button[@type='submit']").click();
        
        
        
        Thread.sleep(4000);
        
        driver.close();

}
}
