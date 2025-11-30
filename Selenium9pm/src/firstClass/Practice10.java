package firstClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice10 {
	
public static void main(String[] args) throws Exception {
		
		
		
		
		String url="https://snaffle.com.au/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
	//	driver.manage().window().maximize();
		
		WebElement search=driver.findElement(By.xpath("//input[@type='search']"));
		search.click();
		Thread.sleep(6000);
		
		//WebElement close=driver.findElement(By.xpath("//button[@title='close']"));
		//search.click();
		
		
	    search.sendKeys("laptops");
		search.sendKeys((Keys.ENTER));
		Thread.sleep(6000);
		
			
		for(int i=0; i<3; i++) {
			List<WebElement> viewproduct=driver.findElements(By.xpath("//span[text()='View Product']"));
			if(i<viewproduct.size() ) {
				viewproduct.get(0).click();
				Thread.sleep(2000);
				WebElement addcart=driver.findElement(By.xpath("//i[@class='fas fa-sm fa-plus']"));
				Thread.sleep(3000);
				
				addcart.click();
				Thread.sleep(2000);
				
				
				
				
			}
			
			
		}
		
		 WebElement gocart=driver.findElement(By.xpath("//span[@class='cart-total']"));
			gocart.click();
			Thread.sleep(3000);
			
			List<WebElement> price=driver.findElements(By.cssSelector(".standard"));
			Thread.sleep(3000);
			
			
			
			int count=0;
			for(WebElement prices:price) {
				System.out.println(prices.getText());
				count++;
				
				if(count==3) {
				
				break;
			}
			}
			
			
			
		//int count=0;
		/*for(int i=0; i<3; i++) {
			List<WebElement> remove=driver.findElements(By.xpath("//i[@class='fa fa-times']"));
			if(remove.size()>0) {
				remove.get(0).click();
				Thread.sleep(3000);
				
			//	count++;
			}
				
			}
		
		WebElement addagain=driver.findElement(By.xpath("//a[text()='Add some Products!']"));
		addagain.click();
		Thread.sleep(3000);
		
		for(int i=0; i<3; i++) {
			List<WebElement> viewproductagain=driver.findElements(By.xpath("//span[text()='View Product']"));
			if(i<viewproductagain.size() ) {
				viewproductagain.get(i).click();
				Thread.sleep(2000);
				WebElement addcartagain=driver.findElement(By.xpath("//i[@class='fas fa-sm fa-plus']"));
				Thread.sleep(3000);
				
				addcartagain.click();
				Thread.sleep(2000);
			}
			
		}
		
		 WebElement gocartagain=driver.findElement(By.xpath("//span[@class='cart-total']"));
			gocartagain.click();
			Thread.sleep(2000);
			
		/*for(int i=0; i<=3; i++) {
			List<WebElement> addcart=driver.findElements(By.xpath("//i[@class='fas fa-sm fa-plus']"));
			if(addcart.size() >=0) {
				addcart.get(0);
				addcart.get(0).click();
				
			}
			
			Thread.sleep(6000);
		}*/
		
		/*List<WebElement> viewproduct=driver.findElements(By.xpath("//span[text()='View Product']"));	    
		viewproduct.iterator();
		
		int count=0;
		for(WebElement products:viewproduct) {
			products.click();
			
			 WebElement addcart=driver.findElement(By.xpath("//i[@class='fas fa-sm fa-plus']"));
		  		addcart.click();
			
			
			count++;
			if(count==3) {
				break;
			}
					
		}
	
		/*List< WebElement> addcart=driver.findElements(By.xpath("//i[@class='fas fa-sm fa-plus']"));
	  		addcart.iterator();
	  	   
	  		int count2=0;
	  		for(WebElement addcart2:addcart) {
	  		addcart2.click();
	  		Thread.sleep(3000);
	  		count2++;
	  		if(count2==3) {
	  			break;
	  		}
	  		}*/
	  	   
	  	   
	  	// WebElement gocart=driver.findElement(By.xpath("//span[@class='cart-total']"));
			//gocart.click();
			//Thread.sleep(3000);
		
		//List<WebElement> remove=driver.findElements(By.xpath("//span[@data-a-selector='decrement-icon']"));
	//	remove.iterator();		
	//	int count1=0;
	//	for(WebElement delete:remove) {
	//		delete.click();
			
			
			
		//	count1++;
		//	if(count1==3) break; {
			
		//	}
					
	//	}
		
		
	/*for(int i=0; i<=3; i++) {
		List<WebElement> remove=driver.findElements(By.xpath("//span[@data-a-selector='decrement-icon']"));
		if(remove.size() >0) {
			remove.get(0);
			remove.get(0).click();
			
		}
		Thread.sleep(3000);
		
	}*/
	
	
}
		}