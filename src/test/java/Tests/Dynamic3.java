package Tests;

import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dynamic3 {

	
@Test
	
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/clothing-and-accessories/bottomwear/trouser/men-trouser/pr?sid=clo%2Cvua%2Cmle%2Clhk&otracker=categorytree&p%5B%5D=facets.occasion%255B%255D%3DFormal&otracker=nmenu_sub_Men_0_Formal%20Trousers");
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");
		
		//from the html structure, I have fetched the price of an item by using x path by traversing
		WebElement price = driver.findElementByXPath("//*[text()='Men Slim Fit Black Viscose Rayon Trousers']/following::div[1]/following::div[1]/child::div[1]");
		
		String text = price.getText();
		
		System.out.println(text);
		
		

		
		
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		
//		js.executeScript("window.scrollBy(0,500);");
		
		
}}
