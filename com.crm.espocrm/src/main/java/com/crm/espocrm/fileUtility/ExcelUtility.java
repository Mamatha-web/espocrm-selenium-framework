package com.crm.espocrm.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.crm.espocrm.ipathUtility.IpathUtility;

public class ExcelUtility {

	public String getDataFRomExcel(String sheetName, int rowNum, int celNum) throws Throwable {

		FileInputStream fis2 = new FileInputStream(IpathUtility.excelUtility);
		Workbook wb = WorkbookFactory.create(fis2);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
	}

	public int getRowcount(String sheetName) throws Throwable {
		FileInputStream fis2 = new FileInputStream(IpathUtility.excelUtility);
		Workbook wb = WorkbookFactory.create(fis2);
		int rowcount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowcount;
	}

	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data) throws Throwable {

		FileInputStream fis2 = new FileInputStream(IpathUtility.excelUtility);
		Workbook wb = WorkbookFactory.create(fis2);
		wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).setCellValue(data);;

		FileOutputStream fos = new FileOutputStream(IpathUtility.excelUtility);
		wb.write(fos);
		wb.close();
	}

}
