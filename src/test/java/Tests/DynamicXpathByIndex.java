package Tests;

import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicXpathByIndex {
	
	
@Test
	
	public void main()
	{
		
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/mens-footwear/pr?sid=osp,cil&otracker=nmenu_sub_Men_0_Footwear&fm=neo%2Fmerchandising&iid=M_33c04a3a-e1a1-4ebb-8004-00004577813d_1_X1NCR146KC29_MC.3CXY05SIURAH&cid=3CXY05SIURAH");
		
		
		//from the html structure, I have fetched the price by using xpath by Index
		WebElement price = driver.findElementByXPath("(//div[@class='hZ3P6w'])[7]");
		
		String text = price.getText();
		
		System.out.println(text);
	
	
	}
}
