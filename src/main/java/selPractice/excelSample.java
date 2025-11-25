package selPractice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class excelSample {
	public static void main(String[] args) throws IOException  {

	File path = new File("/Users/madhumathi/Documents/sample.xlsx");
	FileInputStream fis = new FileInputStream(path);
XSSFWorkbook wb = new XSSFWorkbook(fis);
XSSFSheet sheet = wb.getSheet("Test");

int rowCount = sheet.getLastRowNum();
int colCount = sheet.getRow(0).getLastCellNum();

for (int i = 0; i <=rowCount; i++) {
    Row row = sheet.getRow(i);
    //for (int j = 0; j < colCount; j++) {
       /*FOR ACCESS AND PRINT ALL ROWS
    	Cell cell = row.getCell(j);
    	
        System.out.print(cell + "\t");
        */
    	Cell cell = row.createCell(8);
    	cell.setCellValue("Status");

    }
   // System.out.println();
 XSSFSheet sheet1 =wb.createSheet("TestData");
Row row= sheet1.createRow(0);
Cell cell=row.createCell(1);
cell.setCellValue("jdkjdka");


    FileOutputStream fos = new FileOutputStream(path);
    wb.write(fos); 
    fos.close();
    fis.close();
    wb.close();
}

}
