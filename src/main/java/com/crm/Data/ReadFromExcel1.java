package com.crm.Data;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel1 {
	public static String SingleData(String path, String sheet, int row, int colom) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheet);
		String data = sh.getRow(row).getCell(colom).toString();
		return data;
	}

		public static String[][] multipleDara(String path, String sheet ) throws EncryptedDocumentException, IOException{
			FileInputStream fis = new FileInputStream(path);
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh = wb.getSheet(sheet);
			int row = sh.getPhysicalNumberOfRows();
			int colom = sh.getRow(0).getPhysicalNumberOfCells();
			String [][] str = new String[row][colom];
			for (int i = 0; i < row; i++) {
				for (int j = 0; j <colom; j++) {
					str[i][j] = sh.getRow(i).getCell(j).toString();
					
				}
				
			}
			return str;
		}
}
