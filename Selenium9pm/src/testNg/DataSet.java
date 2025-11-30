package testNg;

import java.io.FileInputStream;
import java.io.IOException;
 
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
 
public class DataSet {
 
	
	@DataProvider(name = "credentialsExcel")
    public void getDataFromExcel() throws IOException {
 
	FileInputStream file=new FileInputStream("C:\\Users\\hp\\Documents\\Book4.xlsx");//
		
		Workbook work=WorkbookFactory.create(file);//it use to open the excel file
	 
	
		
		Sheet sht= work.getSheet("Sheet1");
		
		for (Row row : sht) {
		    for (Cell cell : row) {
		          System.out.print(cell.getStringCellValue() + "\t");
		    }
		}
	}
	
}
	    
	   
	
	
	/*	@DataProvider(name="credentialshardcore")
		public Object[][] Data() {
			Object [][] value= new Object[4][2];
			
			value[0][0]="akaashkumar";
			value[0][1]="akash4556";
			
			value[1][0]="ajaykumar";
			value[1][1]="ajay6779";
			
			value[2][0]="ajay6779";
			value[2][1]="ajit778";
			
			return value;
			
		}
		
}*/
		
	
	/*@DataProvider(name="loginCreds")
	public Object[][]  dataSet() {

		Object[][] data=new Object[4][2];
		data[0][0]="akash@gmail.com";
		data[0][1]="password";
		
		data[1][0]="akash1@gmail.com";
		data[1][1]="password1";
		
		data[2][0]="akash2@gmail.com";
		data[2][1]="password2";
		
		data[3][0]="akash3@gmail.com";
		data[3][1]="password3";



		
		return data;
	}
	

	@DataProvider(name="search")
	public Object[][]  searchproductDataSet() {

		Object[][] data=new Object[4][2];
		data[0][0]="akash@gmail.com";
		data[0][1]="password";
		
		data[1][0]="akash1@gmail.com";
		data[1][1]="password1";
		
		data[2][0]="akash2@gmail.com";
		data[2][1]="password2";
		
		data[3][0]="akash3@gmail.com";
		data[3][1]="password3";



		
		return data;
	}*/


