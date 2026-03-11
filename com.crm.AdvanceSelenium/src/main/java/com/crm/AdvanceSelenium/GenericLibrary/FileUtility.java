package com.crm.AdvanceSelenium.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class FileUtility {
	
	public String readDataFromPropeetyFile(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream(IpathConstants.propertyPath);
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		
		return data;
	}
	
	public String readStringDataFromExcelFile(String sheet,int row,int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream(IpathConstants.excelPath);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		
		return data;
		
	}

}
