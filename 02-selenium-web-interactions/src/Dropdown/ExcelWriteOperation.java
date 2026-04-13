package Dropdown;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriteOperation {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String fpath = "D:\\ExcelFile\\WriteExcel.xlsx";
		File file;
		FileOutputStream fos;
		XSSFWorkbook wb;
		XSSFSheet sheet,sheet2;
		XSSFRow row,row2;
		XSSFCell cell,cell2;
		
		file = new File(fpath);
		fos = new FileOutputStream(file);
		wb = new XSSFWorkbook();
		sheet = wb.createSheet("CTA");
		
		row = sheet.createRow(0);
		cell=row.createCell(0);
		cell.setCellValue("CTA Testing");
		
		sheet2 = wb.createSheet("Nitin");
		row2 = sheet2.createRow(1);
		cell2 = row2.createCell(1);
		cell2.setCellValue("CTAPune");
		
		wb.write(fos);
		wb.close();
		fos.close();
	}
}


