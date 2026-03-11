package Tests;

import org.testng.annotations.Test;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicNSEAlldataFromRow {
	
    @Test
    public void main() throws InterruptedException {

        WebDriverManager.firefoxdriver().setup();
        FirefoxDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.nseindia.com/market-data/live-equity-market");

        Thread.sleep(3000);

        // Step 1: Locate the entire Maruti row
        WebElement row = driver.findElementByXPath("//a[text()='MARUTI']/ancestor::tr");

        // Step 2: Fetch ONLY the cells under that row
        List<WebElement> allData = row.findElements(By.tagName("td"));

        // Step 3: Print the row data
        for(WebElement cell : allData) {
            System.out.println(cell.getText());
            
        }
    }
}
