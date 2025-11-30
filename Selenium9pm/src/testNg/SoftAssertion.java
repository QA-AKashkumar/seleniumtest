package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;;

public class SoftAssertion {

	
	
	@Test
	public void Homepage()throws Exception{
		WebDriver driver=new ChromeDriver();
		SoftAssert sf=new SoftAssert();
		
	sf.assertEquals(false, false);
		//Assert.assertEquals(true, false);
		System.out.println("234");
		
		sf.assertEquals(true, false);
		//Assert.assertEquals(true, false);

		System.out.println("456");
		
		sf.assertEquals(18, 19);
		//Assert.assertEquals(false, false);

		System.out.println("678");
		
sf.assertAll();
	}
}
