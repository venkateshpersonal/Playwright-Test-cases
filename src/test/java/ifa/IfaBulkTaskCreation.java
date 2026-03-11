package ifa;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IfaBulkTaskCreation {


	
	@Test(invocationCount = 0)
	public void assignMultipleTasks() throws InterruptedException {
	    WebDriverManager.firefoxdriver().setup();
	    FirefoxDriver driver = new FirefoxDriver();

	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

	    driver.get("https://qa.ifaclick.com/login");
	    driver.findElementById("email").sendKeys("venkatesh.prasad@techcanopy.com");
	    driver.findElementById("password").sendKeys("Manuvenky7#");
	    driver.findElementByXPath("//button[@type='submit']").click();

    // Navigate to Tasks tab
	    driver.findElementByXPath("//span[text()='Tasks']").click();

	    for (int i = 615; i <= 720; i++) {
	        // Click "Add Task" button
	        driver.findElementByXPath("//button[contains(text(),'Add Task')]").click();
	        Thread.sleep(1000); // wait for modal

	        // Fill task details
	        String title = "Follow up with client " + i;
	        driver.findElementById("task-title").sendKeys(title);
	        driver.findElementById("description").sendKeys("Notification regarding " + title);

        // Set due date
        driver.switchTo().activeElement().sendKeys(Keys.TAB, Keys.TAB, Keys.TAB, "13/08/2025");

        // Assign to lead (static here as example)
	        driver.findElementById("task-related-to").click();
	        driver.switchTo().activeElement().sendKeys(Keys.ARROW_DOWN, "Venkatesh QA", Keys.ENTER);
	        driver.findElementByXPath("//div[text()='Venkatesh QA ']").click();


        // Submit task
        driver.findElementByXPath("//button[@type='submit']").click();

        Thread.sleep(2000); // short pause between tasks
    }

    driver.close();
	}



}
