package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static String getParticularCellData(int rowValue, int columnValue) {
	
		String data = null;
		
		try {
			File file = new File("C:\\Users\\dell\\eclipse-workspace\\Maven_Project\\Excel\\DataDriven_IPT.xlsx");
			//Syntax --> Workbook reference = new XSSFWorkbook;
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet3");
			Row row = sheet.getRow(1);
			Cell cell = row.getCell(1);
			DataFormatter dataformat = new DataFormatter();
			String formatcell = dataformat.formatCellValue(cell);
			
		} catch (Exception e) {
			e.printStackTrace();		
		}
	return data;
	}
	
	public static void main(String[]args) {
		getParticularCellData(1,1);
		System.out.println("Maven Project");
	}
}
