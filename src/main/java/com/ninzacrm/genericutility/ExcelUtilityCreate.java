package com.ninzacrm.genericutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilityCreate {
	public String toGetDataFromExcel(String SheetName,int r, int c)throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/CreateCampaign.xls.xlsx");
				
				Workbook wb= WorkbookFactory.create(fis);
				
			    Sheet	sh=wb.getSheet(SheetName);
			    
			   Row row=sh.getRow(r);
			   
			  Cell cell=row.getCell(c);
			  
			 String Value=cell.getStringCellValue();
			 
				return Value;
				
			}

}
