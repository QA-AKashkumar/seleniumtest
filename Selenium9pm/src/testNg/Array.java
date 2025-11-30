package testNg;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Array {
	

	
	@DataProvider(name="array")
	public Object[][] arrays (){
		{
	String [] array1= {"akashkumar566@", "ajitkumar567@", "vishal4567@", "yashpal3737@"};
	String [] array2 = {"883392929", "53632722", "536728282", "637382998"};
	
	Object[][] data=new Object[array2.length][2];
//	Object[][] data2=new Object[array1.length][2];
	
	
	for(int i=0; i<array2.length; i++) {
		for(int i1=0; i1<array1.length; i1++) {	
		data[i1][0]=array1[i1];
		data[i][1]=array2[i];
		
		}
	}
	 
	 return data;
	
		}
	
	}
}

		
		/*int ssk=array1.length;
		 Object[][] data =new Object[ssk][3];
		 
		 for(int ak=0; ak<ssk; ak++) {
			 
			 data [ak][0]=array1[ak];
			 data [ak][1]=array2[ak]*/
			
	
	  
	
//}

