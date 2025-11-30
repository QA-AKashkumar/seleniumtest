package firstClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Practice7 {
	
	
	static List<WebElement> cart;
	static WebDriver driver;
	public static void main(String[] args) throws Exception {
		
		
		
		
		String url="https://www.amazon.in/";
		
		WebDriver driver= new EdgeDriver();
		
		driver.get(url);
		
		Thread.sleep(3000);
		
		driver.manage().window().maximize();
		
		
		WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
		search.click();
	    search.sendKeys("laptops");
		search.sendKeys((Keys.ENTER));
		Thread.sleep(3000);
		
	
		

		List<WebElement> cart=driver.findElements(By.xpath("//button[text()='Add to cart']"));
		for(int i=0; i<=cart.size(); i++) {
			//List<WebElement> cart=driver.findElements(By.xpath("//button[text()='Add to cart']"));
			if(i==0 || i==8) {
		   	cart.get(i).click();
			}
				
			}
		
		/*for(int i=0; i<3; i++) {
			List<WebElement> cart=driver.findElements(By.xpath("//button[text()='Add to cart']"));
			if(i<cart.size()) {
				cart.get(i).click();
			}
			
			
		}*/
		/*List<WebElement> cart=driver.findElements(By.xpath("//button[text()='Add to cart']"));
		cart.iterator();
		
		int count=0;
		for(WebElement carts:cart) {
			carts.click();
			
			
			
			count++;
			if(count==3) {
				break;
			}
					
		}*/
		Thread.sleep(3000);
		WebElement gocart=driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
		gocart.click();
		Thread.sleep(3000);
		
		//List<WebElement> remove=driver.findElements(By.xpath("//span[@data-a-selector='decrement-icon']"));
	//	remove.iterator();		
	//	int count1=0;
	//	for(WebElement delete:remove) {
	//		delete.click();
			
			
			
		//	count1++;
		//	if(count1==3) break; {
			
		//	}
					
	//	}
		
		
	for(int i=0; i<=3; i++) {
		List<WebElement> remove=driver.findElements(By.xpath("//span[@data-a-selector='decrement-icon']"));
		if(remove.size() >0) {
			remove.get(0);
			remove.get(0).click();
			Thread.sleep(3000);
		}
		
		
	}
	
	WebElement homepage=driver.findElement(By.xpath("//a[@id='nav-logo-sprites']"));
	homepage.click();
	Thread.sleep(3000);
	
	WebElement searchagain=driver.findElement(By.xpath("//input[@type='text']"));
	searchagain.click();
    searchagain.sendKeys("phones");
	searchagain.sendKeys((Keys.ENTER));
	Thread.sleep(3000);
	
	//WebElement image=driver.findElement(By.xpath("//img[@class='s-image']"));
	//image.click();
	//Thread.sleep(3000);

	WebElement cartagain=driver.findElement(By.xpath("//button[text()='Add to cart']"));
	cartagain.click();
	Thread.sleep(3000);
	
	WebElement addcart=driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
	
	addcart.click();
	
		
		
		
		
	}
}
