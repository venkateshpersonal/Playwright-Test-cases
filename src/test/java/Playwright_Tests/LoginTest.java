package Playwright_Tests;

	import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
	import com.microsoft.playwright.*;
	import org.testng.annotations.*;

	public class LoginTest {

	    Playwright playwright;
	    Browser browser;
	    Page page;

	    @BeforeMethod
		@BeforeClass
	    public void setUp() {
	        playwright = Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); // headless(true) for silent mode
	        page = browser.newPage();
	    }

	    
	    @Test
	    public void loginTest() {
	        page.navigate("https://practicetestautomation.com/practice-test-login/");

	        // Fill in credentials
	        page.fill("#username", "student");
	        page.fill("#password", "Password123");
	        page.click("#submit");

	        // Validate login by checking title or success message
	        String pageTitle = page.title();
	        System.out.println("Page title after login: " + pageTitle);

	        String successText = page.locator("h1").textContent();
	        assert successText.contains("Logged In Successfully");
	    }

	    @AfterMethod
		@AfterClass
	    public void tearDown() {
	        browser.close();
	        playwright.close();
	    }
	}



