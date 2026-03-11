package Tests;

import org.testng.annotations.Test;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dynamic4 {

	
		
		@Test
		
		public void main()
		{
			
			WebDriverManager.firefoxdriver().setup();
			
			FirefoxDriver driver = new FirefoxDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.flipkart.com/fk-sasalele-sale-tv-and-appliances-may25-at-store?param=3783&fm=neo%2Fmerchandising&iid=M_1fe89f6a-ca43-4f4a-b524-dcd48e616c52_1_X1NCR146KC29_MC.YX88A89LFA7C&cid=YX88A89LFA7C");
			
			//xpath by index
//			WebElement price = driver.findElementByXPath("(//span[@class='PvbNMB'])[9]");
			
			
			//WebElement price = driver.findElementByXPath("//*[@title='Samsung Guru Music 2' and @class='pIpigb']//following::span[2]");

			
			List<WebElement> price = driver.findElementsByXPath("//a[text()='MarQ by Flipkart 2024 Model 1.5 Ton 5 Star Split Inverter 4-in-1 ...']//following::div[6]");

			
			for(WebElement x:price)
				
			{
				String textprice = x.getText();
				
				System.out.println("text prices:"+textprice);

			}
			
			
			
		

	}

}
