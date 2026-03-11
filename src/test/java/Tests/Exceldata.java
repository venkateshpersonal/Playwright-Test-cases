package Tests;

import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Exceldata {

	@Test
	
	public void main() throws IOException
	{
		
		
		
		//load file
		
		FileInputStream fis = new FileInputStream("/home/venkatesh/Downloads/IFA Test scenarios(18-Nov-25).xlsx");
		
		
		
		//load workbook
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		//load sheet
		
		XSSFSheet sheet = wb.getSheet("Sheet1");
		
		//get the row, and value
		
		
	    String value = sheet.getRow(19).getCell(1).getStringCellValue();
		
		
		System.out.println("the data is:"+ value);
		
		
		
		
	}
	
	
	
}
