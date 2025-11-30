package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class String_into_Char  {

	public static void main(String[] args) throws Exception {
		
		String name="AKASH KUMAR";
		
		
		//char[] characters=name.toCharArray();
		
		
		for(char ch:name.toCharArray()) {
			
			System.out.println(ch);
		}
		
		
		
	}
		
		
      
}
