package ifa;

	

	import java.io.FileInputStream;
import java.io.FileReader;
	import java.util.List;
	import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.firefox.FirefoxDriver;


	import io.github.bonigarcia.wdm.WebDriverManager;

	public class AmazonDataDriverTestExcelFile {
	    
	    @org.testng.annotations.Test
	    public void Test() throws Exception {
	        
	        // Load Excel file
	        FileInputStream fis = new FileInputStream("/home/venkatesh/Downloads/testData.xlsx");
	        Workbook workbook = WorkbookFactory.create(fis);
	        Sheet sheet = workbook.getSheetAt(0); // First sheet

	        // Loop through rows (ignoring header row at 0)
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row row = sheet.getRow(i);
	            String searchItem = row.getCell(0).getStringCellValue(); 
	            WebDriverManager.firefoxdriver().setup();
	            FirefoxDriver driver = new FirefoxDriver();
	            
	            driver.manage().window().maximize();
	            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	            
	            driver.get("https://www.amazon.in/");
	            driver.findElementById("twotabsearchtextbox").sendKeys(searchItem);
	            driver.findElementByXPath("//input[@type='submit']").click();
	            
	            driver.quit();
	        }
	    }
	}



