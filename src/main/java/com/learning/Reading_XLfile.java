package com.learning;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;

public class Reading_XLfile {

	public static void main(String[] args) throws IOException {
		XSSFWorkbook ExcelWBook=null; 
		XSSFSheet Sheet;
		//XSSFRow Row;
		//XSSFCell Cell;

		//create an object of file class to open file
		File excelfile =new File("C:\\Users\\devpr\\eclipse-workspace\\SeleniumLearning\\TestData.xlsx");
		FileInputStream inputStream = null;
		//create an object of fileInputStream class to open Excel file
		try {
			inputStream=new FileInputStream(excelfile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
		ExcelWBook=new XSSFWorkbook(inputStream);
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		Sheet=ExcelWBook.getSheetAt(0);
		int ttlRows=Sheet.getLastRowNum()+1;
		int ttlcells=Sheet.getRow(0).getLastCellNum();
		for(int currentRow=0;currentRow<ttlRows;currentRow++) {
			
			for(int currentcell=0;currentcell<ttlcells;currentcell++) {
				System.out.print(Sheet.getRow(currentRow).getCell(currentcell).toString()+ "\t");
				
			}
			System.out.println();
		}
	}

}
