package excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class accessRowNCell {
ArrayList<String> a = new ArrayList<String>();
	public ArrayList<String> sheetAccess(String TestcaseName, String SheetName) throws IOException {
	FileInputStream fis = new FileInputStream("/Users/madhumathi/Documents/sample.xlsx");
	XSSFWorkbook workbook = new XSSFWorkbook(fis);
	int sheets=workbook.getNumberOfSheets();
	for(int i=0; i<sheets; i++) {
		XSSFSheet sheet=workbook.getSheetAt(i);
		System.out.println(sheet.getSheetName());

	if(sheet.getSheetName().equalsIgnoreCase(SheetName)) {
	Iterator<Row> rows = sheet.iterator();
	Row firstrow = rows.next();
	Iterator<Cell> ce= firstrow.cellIterator();
	int columnNo =0;
	int count =0;
	while(ce.hasNext()) {
	Cell cell= ce.next();

	if(cell.getStringCellValue().equalsIgnoreCase("TestCases")) {
		columnNo= count;		
		
	}
	count++;
	
	}
	System.out.println(count);
	while(rows.hasNext()) {
	Row r =rows.next();
	System.out.println(r.getCell(columnNo).getStringCellValue());
	if (r.getCell(columnNo).getStringCellValue().equalsIgnoreCase(TestcaseName)) {
	
		while(ce.hasNext()) {
			Cell c = ce.next();
			System.out.println(c.getStringCellValue());
			if(c.getCellType()==CellType.STRING) {
			System.out.println(a.add(c.getStringCellValue()));
			System.out.println(a.get(i)); 
			}
			else {
				a.add(NumberToTextConverter.toText(c.getNumericCellValue()))	;

			}
		}
	}
	}
		
	}}
	for (String  s: a) {
	System.out.println(s);
	}
	//System.out.println(a.get(0));
	//System.out.println(a.get(1));
	//System.out.println(a.get(2));

	workbook.close();

	return a;
}
	public static void main(String[] args) throws IOException {
		accessRowNCell ar = new accessRowNCell();
		ar.sheetAccess("Add Profile", "Test");
	}
}