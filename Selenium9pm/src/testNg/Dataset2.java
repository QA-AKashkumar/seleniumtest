package testNg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.formula.functions.Column;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class Dataset2 {



@DataProvider(name = "credentialsExcel")
public Object[][] getDataFromExcel() throws IOException {

FileInputStream file=new FileInputStream("C:\\Users\\hp\\Documents\\Book4.xlsx");//
	
	Workbook work=WorkbookFactory.create(file);//it use to open the excel file
 

	
	Sheet sht= work.getSheet("Sheet1");

	
	int totalrows=sht.getPhysicalNumberOfRows();
	int totalcolumns=sht.getRow(0).getPhysicalNumberOfCells();
	Object[][] data = new Object[totalrows-1][totalcolumns];
	 
	
   for (int i=1;  i <totalrows; i++) {
        Row row = sht.getRow(i);
        for (int j=0; j < totalcolumns; j++) {
         //Cell column = row.getCell(j);
        Cell cell=null;
        	      
         
          if(row!=null) {
        	  cell=row.getCell(j,Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);         
        }
        if(cell==null) { 
      //  Object cell = null;
		
        	
            data[i-1][j]="";
            
            
        }
        else {
        	data[i-1][j] = cell.getStringCellValue();
    }
    
        
    }
	
}
return data;   
}
}
	
	/*int totalrows=sht.getLastRowNum();
    int totalcolumns=sht.getRow(0).getLastCellNum();
	Object[][] data=new Object[totalrows][totalcolumns];
	 int i =0;
	 
	
	 for (Row row : sht) {
     if (row.getRowNum()==0) continue;
	  int j=0;
	    for (Cell cell : row) {
	    	
	    	
	        //  System.out.print(cell.getStringCellValue() + "\t");
	          
	          data[i][j]=cell.getStringCellValue();
	          j++;
	          

	    }
       i++;
	}
 return data;      
}
}*/