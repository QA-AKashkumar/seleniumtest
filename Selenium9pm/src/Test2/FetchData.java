package Test2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchData {
	
	
	
public static void main(String[] args) throws IOException {
		
		
	FileInputStream file=new FileInputStream("C:\\Users\\hp\\Documents\\Book4.xlsx");//
	
	Workbook work=WorkbookFactory.create(file);//it use to open the excel file
 

	
	Sheet sht= work.getSheet("Sheet1");
	
	Row rw=sht.getRow(0);
	Cell cl=rw.getCell(0);
	String cellvalue=cl.getStringCellValue();
	
	System.out.println(cellvalue);
	
}
}