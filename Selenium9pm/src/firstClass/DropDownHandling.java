package firstClass;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;



public class DropDownHandling {

	public static void main(String[] args) throws Exception {
		
		
        String url= "https:/www.amazon.in/";	
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		
		driver.manage().window().maximize();
		
		WebElement search=driver.findElement(By.cssSelector("input[id^='twotab']"));
		search.sendKeys("shoes");
		Thread.sleep(3000);
		
		WebElement dropdown=driver.findElement(By.cssSelector("select[id^='searchDrop']"));
	Select selc=new Select(dropdown);
		 //three ways to use select class
		//1.by indexing
		//2.by visible text
		//3.by value
		selc.selectByIndex(42); //by indexing
		//sel.selectByVisibleText("Apps & Games"); 
	//	sel.selectByValue("search-alias=nowstore");
		//Thread.sleep(3000);
		
	//	WebElement hover=driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')] "));
	//	Actions act =new Actions(driver);
	//	act.moveToElement(hover).perform();// for hovering
		
	//	act.contextClick().perform(); // for right click
		
		//act.doubleClick(search).perform(); //for double click on search name
		

	}
		

	}


