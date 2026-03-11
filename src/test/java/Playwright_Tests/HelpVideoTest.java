package Playwright_Tests;

	
	
	
	import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
	import com.microsoft.playwright.*;
	import org.testng.annotations.*;

	public class HelpVideoTest {

	    Playwright playwright;
	    Browser browser;
	    Page page;

	    @BeforeMethod
		@BeforeClass
	    public void setUp() {
	        playwright = Playwright.create();
	        browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)); // visible browser
	        page = browser.newPage();
	    }

	    @Test
	    public void helpVideo() {
	        // Navigate to app
	        page.navigate("https://booking-form-stg.eflag.in");

	        // Login
	        page.locator("#user_email").fill("project@eflag.ai");
	        page.locator("#user_password").fill("12345678");
	        page.locator("input[name='commit']").click();

	        // Click on toggle/button
	        page.locator("//button[@type='button']").click();

	        // Help Video - assuming it's a clickable list item with attribute button="true"
	        
	        page.locator("//li[@button='true']").click();

	        System.out.println(" Help Video clicked successfully.");
	    }

	    @AfterMethod
		@AfterClass
	    public void tearDown() {
	        browser.close();
	        playwright.close();
	    }
	}



