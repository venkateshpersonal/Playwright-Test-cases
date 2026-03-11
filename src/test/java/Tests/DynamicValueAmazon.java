package Tests;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicValueAmazon {
	
	@Test
	public void main()
	
	{
		
		WebDriverManager.firefoxdriver().setup();
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		//driver.get("https://www.amazon.in/gp/bestsellers/?ref_=nav_cs_bestsellers");
		
		driver.get("https://www.amazon.in/gp/browse.html?node=976392031&ref_=navm_em_hmenu_top_categories_0_1_1_7");

		

		
		
		
	
		//WebElement value = driver.findElementByXPath("//div[contains(text(),'DOCTOR EXTRA SOFT Care')]//following::span[4]");

		WebElement value = driver.findElementByXPath("//span[text()='Kreo Harpy 55g Ultra-Light Wired Gaming Mouse with Customizable RGB (13 Modes), 12,800 DPI, 1000Hz Polling Rate, Symmetrical Ergonomic Design and Braided Cable']//following::span[13]");

		
	
		 String text = value.getAttribute("textContent");
		 
		 System.out.println("text:"+text);
	 
		

		
	
		
	}
	
	
	

}
