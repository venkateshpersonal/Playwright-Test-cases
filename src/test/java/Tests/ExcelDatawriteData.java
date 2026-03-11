package Tests;

import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class ExcelDatawriteData {
	
	@Test
	
	public void main() throws IOException
	
	{
		
		FileInputStream fis = new FileInputStream("/home/venkatesh/Documents/sampleLoc.xlsx");
		
		try (XSSFWorkbook wb = new XSSFWorkbook(fis)) {
			XSSFSheet sheet = wb.getSheet("Sheet1");
			
	        // WRITE value (row 2, cell 2)
			 sheet.getRow(2).getCell(2).setCellValue("92415");
			
			 
		        // Save the Excel
			 
			FileOutputStream fos = new FileOutputStream("/home/venkatesh/Documents/sampleLoc.xlsx");
			
			wb.write(fos);
//			fos.close();
//			wb.close();
//			fis.close();
			
			System.out.println("Value written successfully");
			
			
		}
	}
	

}
