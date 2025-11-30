package firstClass;

		
		
		import java.util.List;

import org.openqa.selenium.By;
		import org.openqa.selenium.Keys;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.edge.EdgeDriver;


		public class Practice4 {

			public static void main(String[] args) throws Exception {
				
				String url="https://www.amazon.com/";
				
				WebDriver driver=new EdgeDriver();
				
				driver.get(url);
				
				WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
				
				search.click();
				search.sendKeys("phones");
				search.sendKeys((Keys.ENTER));
				
				List<WebElement> phones=driver.findElements(By.xpath("//button[text()='Add to cart']"));
				////span[@class='a-button-inner
			phones.iterator();
			
				 
		int count=0;
				for(WebElement phone:phones) {
					phone.click();
					
					WebElement cart=driver.findElement(By.id("nav-cart"));
					cart.click();
					
					WebElement checkout=driver.findElement(By.className("a-button-input"));
					checkout.click();
				
					count ++;
					if (count==5) {}

				//for (int i = 0; i < phones.size(); i++) {
		         //   if (i >= 5) break; 
					
			//	}
				}
	}

}
