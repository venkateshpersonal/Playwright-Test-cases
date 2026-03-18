package Work_Order_Test;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample1 {
	
	
@Test
		
public void testpl()

{
	
	Playwright playwright = Playwright.create();
	
	Browser browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
	
	 Page page = browser.newPage();
	 
	 page.navigate("https://qa.ifaclick.com/login");
	 
	 page.locator("#email").fill("venkatesh.prasad@techcanopy.com");
	 
	 page.locator("#password").fill("Manuvenky7#");
	 
	 page.locator("//button[@type='submit']").click();
	
		
		

	}

}
