package Tests;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertNPopup {
	
	@Test(groups= {"smoke"})
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://demo.automationtesting.in/Alerts.html");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	
		//alert and confirmation pop up
		
		driver.findElementByXPath("//button[@class='btn btn-danger']").click();
	
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		
		Thread.sleep(3000);
		
		//pop up/alert  with cancel and ok button, clicked on cancel wit dismiss
		
		driver.findElementByXPath("//a[text()='Alert with OK & Cancel ']").click();
		
		driver.findElementByXPath("//button[@class='btn btn-primary']").click();
		
		driver.switchTo().alert().dismiss();

		
		//pop up with text box send keys
		
		
		driver.findElementByXPath("//a[text()='Alert with Textbox ']").click();
		
		driver.findElementByXPath("//button[@class='btn btn-info']").click();
		
		
		

		
		


		

		

		

		
	

}
}