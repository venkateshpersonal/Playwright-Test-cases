package Work_Order_Test;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sel12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.firefoxdriver().setup();
	    WebDriver	driver=new FirefoxDriver();
	    
	    driver.manage().window().maximize();
	    
	    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	    
	    driver.get("https://qa.ifaclick.com/login");
	    
	    driver.findElement(By.xpath("//input[@type='email']")).sendKeys("venkatesh.prasad@techcanopy.com");
	    
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Manuvenky7#");
	    
	    driver.findElement(By.xpath("//button[text()='Login']")).click();

	}

}
