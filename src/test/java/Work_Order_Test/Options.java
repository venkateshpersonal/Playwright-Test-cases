package Work_Order_Test;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Options {
	
	
	
	@Test
	
	public void main()
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		
		driver.manage().window().maximize();
		
		driver.get("https://www.ecommerce/Mens");
		
		
		WebElement dropdown = driver.findElementByXPath("//input[@class='dropdow']");
		
		Select sel = new Select(dropdown);
		
		List<WebElement> allOptions = sel.getOptions();
		
		
		for(WebElement x:allOptions)
			
		{
			
			String data = x.getText();
			
			
			
		
			System.out.println(data);
		}
		
	}
	
	
	

}
