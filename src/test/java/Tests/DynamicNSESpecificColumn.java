

	package Tests;

	import org.testng.annotations.Test;
	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.Test;
	import io.github.bonigarcia.wdm.WebDriverManager;

	public class DynamicNSESpecificColumn{

	    @Test
	    public void main() throws InterruptedException {

	        WebDriverManager.firefoxdriver().setup();
	        FirefoxDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();
	        driver.get("https://www.nseindia.com/market-data/live-equity-market");

	        Thread.sleep(3000);

	        // Fetch all "High" column values (4th column) for all rows    oe we can use "(//table)[1]//tr/td[4]"
	        
	        
	        List<WebElement> highColumn = driver.findElements(By.xpath("//table//tbody//tr/td[4]"));

	        System.out.println("Total High values: " + highColumn.size());

	        for (WebElement x : highColumn) {
	            System.out.println(x.getText());
	        }

	        
	        Thread.sleep(2000);
	        driver.quit();
	    }
	}

	

