package Tests;

import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelData2 {
	
	
	@Test
	
	public void main() throws IOException
	{
		
		FileInputStream fis = new FileInputStream("/home/venkatesh/Documents/sampleLoc.xlsx");
		
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sheet = wb.getSheet("Sheet1");
		
		
		
		//String value = sheet.getRow(2).getCell(3).getStringCellValue();-----if the data is string
		
		
		
		//If the data is Numeric
//		   String value = sheet.getRow(2).getCell(1).getNumericCellValue();
//		  System.out.println("The data is:"+ value);
		
		
		
		//we can use To stringMethod to get any datatypoe value

		
		 String value = sheet.getRow(2).getCell(1).toString();
			System.out.println("The data is:"+ value);
			
		
		//we can use To stringMethod to get any datatypoe value
		
	}

}
