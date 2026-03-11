package Tests;

import org.testng.annotations.Test;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown {
	
	
	@Test
	public void main() throws InterruptedException
	
	{
		WebDriverManager.firefoxdriver().setup();
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize();
		
         driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/#google_vignette");
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		WebElement dropdown = driver.findElementByTagName("select");
		
		
		//if selact tag do not have atrubute just use Bytagname as select and continue
		
		 Select sel = new Select(dropdown);
		 
		  sel.selectByVisibleText("Argentina");
		  
		  WebElement selectedOption = sel.getFirstSelectedOption();
		  
		 String option = selectedOption.getText();
		 
		 System.out.println(option);
		 
		 
		
		
		
	}

}
