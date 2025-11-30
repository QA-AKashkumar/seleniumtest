package firstClass;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice9 {
	
public static void main(String[] args) throws Exception {
		
		
		
		
		String url="https://www.snaffle.com.au/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		
		WebElement search=driver.findElement(By.xpath("//input[@type='search']"));
		search.click();
	    search.sendKeys("laptops");
		search.sendKeys((Keys.ENTER));
	    Thread.sleep(10000);
	    driver.manage().window().maximize();
	    
	   WebElement viewproduct=driver.findElement(By.xpath("//span[text()='View Product']"));
	  		viewproduct.click();
	  	    Thread.sleep(10000);
	    
	
		
	
		
	  	 WebElement addcart=driver.findElement(By.xpath("//i[@class='fas fa-sm fa-plus']"));
	  		addcart.click();
	  	   Thread.sleep(10000);
	  	   
	  	
	  	   
	    WebElement gocart=driver.findElement(By.xpath("//span[@class='cart-total']"));
		gocart.click();
	    Thread.sleep(10000);
	    
		WebElement price=driver.findElement(By.cssSelector(".standard"));
		Thread.sleep(3000);
		
//		int count=0;
			//for(WebElement prices:price) {
				//System.out.println(prices.getText());
			//	count++;
				
				//if(count==1) {
				
		//	break;
			//}
			//}
		
			
		/*	WebElement remove=driver.findElement(By.xpath("//i[@class='fa fa-times']"));
			remove.click();
			Thread.sleep(3000);
			
			WebElement addagain=driver.findElement(By.xpath("//a[text()='Add some Products!']"));
			addagain.click();
			Thread.sleep(3000);
			
			 WebElement productagain=driver.findElement(By.xpath("//span[text()='View Product']"));
		  		productagain.click();
		  	    Thread.sleep(2000);
		  	    
		  	  WebElement addcartagain=driver.findElement(By.xpath("//i[@class='fas fa-sm fa-plus']"));
		  		addcartagain.click();
		  	   Thread.sleep(2000);
		  	   
		  	 WebElement gocartagain=driver.findElement(By.xpath("//span[@class='cart-total']"));
				gocartagain.click();
				Thread.sleep(2000);*/
				
		  	   
		  	    
		  	    
			
	
			
			
			
					
	  	    
}
}
