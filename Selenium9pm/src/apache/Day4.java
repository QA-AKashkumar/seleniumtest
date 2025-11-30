package apache;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Day4 {

	public static void main(String[] args) throws Exception {
		

			FileInputStream file=new FileInputStream("C:\\Users\\hp\\Documents\\Book4.xlsx");//
				
				Workbook work=WorkbookFactory.create(file);//it use to open the excel file
			 

				
				Sheet sht= work.getSheet("Sheet1");
				
			//	Row rw=sht.getRow(0);
				//Cell cl=rw.getCell(0);
				//String cellvalue=cl.getStringCellValue();
				
				//System.out.println(cellvalue);
				
				for (Row row : sht) {
					
					 if (row.getRowNum()==-5) continue;
				    for (Cell cell : row) {
				          System.out.print(cell.getStringCellValue() + " " );
				    }
				}
			}
	}	

