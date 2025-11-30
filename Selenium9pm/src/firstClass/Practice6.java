package firstClass;



	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;




	public class Practice6 {

		public static void main(String[] args) throws Exception {
			
		
					
					
					String url="https://www.amazon.in/";
					
					WebDriver driver= new EdgeDriver();
					
					driver.get(url);
					
					Thread.sleep(3000);
					
					WebElement search=driver.findElement(By.xpath("//input[@type='text']"));
					search.click();
				    search.sendKeys("laptops");
					search.sendKeys((Keys.ENTER));
					Thread.sleep(3000);
					
					WebElement cart=driver.findElement(By.xpath("//button[text()='Add to cart']"));
					cart.click();
					Thread.sleep(3000);
					
					WebElement gocart=driver.findElement(By.xpath("//span[@id='nav-cart-count']"));
					gocart.click();
					Thread.sleep(3000);
					
					WebElement delete=driver.findElement(By.xpath("//span[@data-a-selector='decrement-icon']"));
					delete.click();
					Thread.sleep(3000);
					
				//	WebElement addagain=driver.findElement(By.xpath("//span[@class='a-truncate-cut']"));
					//addagain.click();
					
					//WebElement addcartagain=driver.findElement(By.xpath("input//[@id='add-to-cart-button']"));
					//addcartagain.click();
					
					WebElement homepage=driver.findElement(By.xpath("//a[@id='nav-logo-sprites']"));
					homepage.click();
					Thread.sleep(3000);
					
					
					WebElement searchagain=driver.findElement(By.xpath("//input[@type='text']"));
					searchagain.click();
				    searchagain.sendKeys("shoes");
					searchagain.sendKeys((Keys.ENTER));
					Thread.sleep(3000);
					
					WebElement image=driver.findElement(By.xpath("//img[@class='s-image']"));
					image.click();
					Thread.sleep(3000);

					WebElement cartagain=driver.findElement(By.xpath("//input[@id='add-to-cart-button']']"));
					cartagain.click(); 
					Thread.sleep(3000);
					
				
					
					
					
					
					
					
					
					

	}

}
