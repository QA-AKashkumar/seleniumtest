package firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseAction {

	public static void main(String[] args) throws Exception {
		
		
		
		
		//all mouse action done with help of action class
		String url="https://www.amazon.in/";
		WebDriver driver=new EdgeDriver();
		driver.get(url);
		//driver.get( "https://www.amazon.in/");
		
		WebElement mouse=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Actions act=new Actions(driver);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	//	driver.manage().window().minimize();
		act.click(mouse).perform();
	   // mouse.click();
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		//mouse.click();
	//    act.click().perform();
	act.contextClick().perform();
	mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
		mouse.sendKeys((Keys.ARROW_DOWN));
	mouse.sendKeys((Keys.ARROW_DOWN));
	act.click().perform();
							
							

	}

}
