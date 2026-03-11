package ifa;

import java.io.FileReader;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.firefox.FirefoxDriver;

import com.opencsv.CSVReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonTest {
    
    @org.testng.annotations.Test
    public void Test() throws Exception {
        
        // Read CSV
        CSVReader reader = new CSVReader(new FileReader("src/test/java/testdata.csv"));
        List<String[]> data = reader.readAll();
        
        // Skip header
        for (int i = 1; i < data.size(); i++) {
            String searchItem = data.get(i)[0]; // first column
            
            WebDriverManager.firefoxdriver().setup();
            FirefoxDriver driver = new FirefoxDriver();
            
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
            
            driver.get("https://www.amazon.in/");
            driver.findElementById("twotabsearchtextbox").sendKeys(searchItem);
            driver.findElementByXPath("//input[@type='submit']").click();
            
            
            
            
            driver.quit();
        }
        reader.close();
    }
}
