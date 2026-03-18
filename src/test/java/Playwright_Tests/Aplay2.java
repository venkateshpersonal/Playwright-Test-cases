package Playwright_Tests;

	
	
	
	import com.microsoft.playwright.*;
	import org.testng.annotations.Test;
	import java.nio.file.Paths;

	public class Aplay2 {

	@Test
	public void testpl() {

	Playwright playwright = Playwright.create();

	Browser browser = playwright.firefox()
	.launch(new BrowserType.LaunchOptions().setHeadless(false));

	
	//Trace Viewer records everything that happened during test execution and lets you replay the test step-by-step.
	BrowserContext context = browser.newContext();

	context.tracing().start(new Tracing.StartOptions()
	.setScreenshots(true)
	.setSnapshots(true)
	.setSources(true));

	Page page = context.newPage();

	page.navigate("https://qa.ifaclick.com/login");

	page.locator("#email").fill("venkatesh.prasad@techcanopy.com");

	page.locator("#password").fill("Manuvenky7#");

	page.locator("button[type='submit']").click();

	page.waitForTimeout(5000);

	context.tracing().stop(new Tracing.StopOptions()
	.setPath(Paths.get("trace.zip")));
	
	//to check trace viver, we should use "npx playwright show-trace trace.zip"--- in cmd
	browser.close();
	playwright.close();

	}
	}


