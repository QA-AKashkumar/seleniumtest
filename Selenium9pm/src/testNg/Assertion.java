package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;;

public class Assertion {

	List<String>cc;
		
		/*@Test
		public void Assertion() {
			
			int age=45;
			assert age >=47:"age should be equal to 45"*/
		
	
	
	@Test
	public void Homepage() throws Exception {
		WebDriver driver=new ChromeDriver();
		//String url="https://www.flipkart.com/";
	driver.get("https://www.flipkart.com/mobile-phones-store?param=4111&fm=neo%2Fmerchandising&iid=M_3a014891-585a-4c3e-acf6-bb02695c6957_1_X1NCR146KC29_MC.AH1NTIJZ241Z&otracker=hp_rich_navigation_2_1.navigationCard.RICH_NAVIGATION_Mobiles%2B%26%2BTablets_AH1NTIJZ241Z&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_2_L0_view-all&cid=AH1NTIJZ241Z");
String actual=driver.getCurrentUrl();
String Expected="https://www.flipkart.com/mobile-phones-store?param=4111&fm=neo%2Fmerchandising&iid=M_3a014891-585a-4c3e-acf6-bb02695c6957_1_X1NCR146KC29_MC.AH1NTIJZ241Z&otracker=hp_rich_navigation_2_1.navigationCard.RICH_NAVIGATION_Mobiles%2B%26%2BTablets_AH1NTIJZ241Z&otracker1=hp_rich_navigation_PINNED_neo%2Fmerchandising_NA_NAV_EXPANDABLE_navigationCard_cc_2_L0_view-all&cid=AH1NTIJZ241Z";
//String Expected="https://www.flipkart.com/";

Assert.assertEquals(actual, Expected);

WebElement view=driver.findElement(By.xpath("//Span[text()='VIEW ALL']"));
view.click();


boolean [] bl= {true,false,};

List<WebElement> actual1=driver.findElements(By.xpath("//span[@class='_1XjE3T']"));
Iterator itr=actual1.iterator();

while(itr.hasNext()) {
	
	WebElement wb=(WebElement) itr.next();
	
	String text=wb.getText();
	
	cc.add(text);
}

List<String> list=Arrays.asList("Mobiles & tablets","fashion","electronics","grocery");
Assert.assertEquals(cc, list,"akash");





 // List<Boolean> list=Arrays.asList(true,false);
  //Assert.assertEquals(false, list.get(1));
  
	}


}

