package Dropdown;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReadWrite {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String fpath = "D:\\ExcelFile\\TestExcel.xlsx";
		File file;
		FileInputStream fis;
		XSSFWorkbook wb;
		XSSFSheet sheet,sheet2;
		XSSFRow row,row2;
		XSSFCell cell,cell2;
		
		file =new File(fpath);
		fis = new FileInputStream(file);
		wb = new XSSFWorkbook(fis);
		sheet = wb.getSheet("TestSheet");
		
		row = sheet.getRow(0);
		cell = row.getCell(0);
		String s1 = cell.getStringCellValue();
		System.out.println("s1: "+s1);
		
		sheet2 =wb.getSheet("Random");
		row2 = sheet2.getRow(1);
		cell2 = row.getCell(1);
		
		String s2 =cell2.getStringCellValue();
		System.out.println("S2: "+s2);
		
		for(Row r: sheet) {
			for(Cell c:r) {
				System.out.println(c.getStringCellValue());
			}
			for(Row r1:sheet2) {
				for(Cell c1: r1){
					System.out.println(c1.getStringCellValue());
//					System.out.println(c1.getNumericCellValue());
				}
			}
			wb.close();
			//fis.close();
			
			}
		
		}
	}
