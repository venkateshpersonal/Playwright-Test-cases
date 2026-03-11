package Tests;

import org.testng.annotations.Test;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class Exceldata3 {


	@Test

	public void main() throws IOException
	{

		FileInputStream fis = new FileInputStream("/home/venkatesh/Documents/sampleLoc.xlsx");

		XSSFWorkbook wb = new XSSFWorkbook(fis);


		XSSFSheet sheet = wb.getSheet("Sheet1");


		//we can use "tostring" method in order to get both integer and string values from cell


		String value = sheet.getRow(2).getCell(1).toString();
		
		System.out.println(value);



	}



}
