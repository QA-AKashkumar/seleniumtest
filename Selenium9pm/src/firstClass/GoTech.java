package firstClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class GoTech {

	public static void main(String[] args) throws Exception {
		
		
		String url="https://grotechminds.com/automate-me/";
		
		WebDriver driver=new EdgeDriver();
		
		driver.get(url);
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	
		WebElement hover=driver.findElement(By.xpath("(//div[@class='elementor-flip-box__layer__overlay'])[5]"));
	
			
		Thread.sleep(3000);
		
		Actions actions = new Actions(driver);
		actions.click(hover).perform();
			
	
		WebElement select=driver.findElement(By.xpath("(//a[@class='elementor-flip-box__button elementor-button elementor-size-sm'])[5]"));
		Actions act = new Actions(driver);
		act.click(select).perform();
		select.click();
		
		//WebElement select1=driver.findElement(By.xpath("(//a[@class='elementor-flip-box__button elementor-button elementor-size-sm'])[5]"));
		//select1.click();
			
		
  		Thread.sleep(3000);
		  		
		/*WebElement firstname=driver.findElement(By.xpath("//input[@id='fname']"));	
		firstname.click();
	  	firstname.sendKeys("AKASH");
  		
  		WebElement lastname=driver.findElement(By.cssSelector("#lname"));	
		lastname.click();
	  	lastname.sendKeys("KUMAR");*/
			
			
			
			
	//	for(int i=0; i<hover.size(); i++) {
	//	List<WebElement> hover=driver.findElements(By.xpath("//div[@class='elementor-flip-box__layer__overlay']"));
		//int count=0;
		//for(WebElement hov:hover) {
			//WebElement selc= driver.findElement(By.xpath("//a[@class='elementor-flip-box__button elementor-button elementor-size-sm']"));
			//selc.click();
			
		//hov.click();
		//for(int i=0; i<hover.size(); i++) {
	
		//	hover.get(0).click();
			//Thread.sleep(2000);
	//	Actions act =new Actions(driver);
		
	
		
		
		
		Thread.sleep(3000);
		
		
		
	//	WebElement selc= driver.findElement(By.xpath("//a[@class='elementor-flip-box__button elementor-button elementor-size-sm']"));
		//selc.click();
		
		
		
		
		
		
	}

}
