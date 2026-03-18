package ApplitoolsEyes;

import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import com.applitools.eyes.selenium.Eyes;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AppTl1 {

	@Test
	public void AnalyticsReportsVisualTest() throws InterruptedException {
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// Initialize Applitools Eyes
		Eyes eyes = new Eyes();

		// 👉 Replace with your API Key
		eyes.setApiKey("rVqftFA9VWeptNnGjSINFmpoMVHs1101NyFjGrG104vmjPY110");
   	try {
			// Start visual testing
			driver = eyes.open(driver, "IFA Application", "Analytics Dashboard Test");

			// Launch app
			driver.get("https://qa.ifaclick.com/login");

			// Login
			driver.findElement(By.id("email"))
			.sendKeys("venkatesh.prasad@techcanopy.com");

			driver.findElement(By.id("password"))
			.sendKeys("Manuvenky7#");
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			// Click Analytics & Reports
			driver.findElement(By.xpath("//span[text()='Analytics & Reports']")).click();

			Thread.sleep(4000);	
			// 🔥 VISUAL CHECKPOINT (Most Important Line)
			eyes.checkWindow("Analytics Dashboard");

			// Close Eyes (Saves baseline)
			eyes.close();
		} finally {
         	driver.quit();
			// Abort if test failed before closing Eyes
			eyes.abortIfNotClosed();
		}
   	//git practice
 // Practice change from practice-branch
   	
	}
	
	
}
