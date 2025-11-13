package org.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExcelRead {
 public static void main(String[] args) throws IOException {
	
	 WebDriver driver = new ChromeDriver();
	 driver.get("https://www.facebook.com/");
	 
//	 1.path of the excel sheet 
	 File f=new File( System.getProperty("user.dir")+"\\ExcelSheet\\testData.xlsx");

//	get the char,objects , audio , files ........
    FileInputStream stream = new FileInputStream(f);
 
//    get the workbook 
    Workbook wk = new XSSFWorkbook(stream);
    
    
//    get the sheet 
    Sheet sheet = wk.getSheet("data");
    
  
//    count the no of rows
    for(int i=0;i<sheet.getPhysicalNumberOfRows();i++) { 
    	

    	Row row = sheet.getRow(i);  
    	
    	for(int j=0;j<row.getPhysicalNumberOfCells();j++) {
    		
    		Cell cell = row.getCell(j);
    		
    		DataFormatter formatter=new DataFormatter();
    		String formatCellValue = formatter.formatCellValue(cell);
    		System.out.println(formatCellValue);
    		
    		
    	
    		
//    		String stringCellValue = cell.getStringCellValue();
//    		System.out.println(stringCellValue);
    		
    	}
    	
    	
    }
    
    
    
    
    
    
    
    
    
//   //get the row 
//    	Row row = sheet.getRow(2);
//    	
////    	get the cell 
//    	Cell cell = row.getCell(0);
//    	
//    	String stringCellValue = cell.getStringCellValue();
//    	
//    	System.out.println(stringCellValue);
//    	
//    	wk.close();
//    	
    	}
}
