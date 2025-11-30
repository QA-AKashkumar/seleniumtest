package firstClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;




public class Practice5 {

	public static void main(String[] args) {
		
	
				
				
				String url="https://www.snaffle.com.au/";
				
				WebDriver driver= new EdgeDriver();
				
				driver.get(url);
				
				WebElement search=driver.findElement(By.xpath("//input[@type='search']"));
				search.click();
			    search.sendKeys("laptops");
				search.sendKeys((Keys.ENTER));
				
				WebElement viewproducts=driver.findElement(By.xpath("//span[text()='View Product']"));
				viewproducts.click();
				
				WebElement addcart=driver.findElement(By.xpath("//span[text()='Add to Cart']"));
				addcart.click();
				
				
		//		WebElement computers=driver.findElement(By.xpath("//a[text()='Computers']"));
				
				//computers.click();
				
				//computers.sendKeys((Keys.ARROW_DOWN));
				//computers.sendKeys((Keys.ENTER));
				
				//WebElement viewproducts=driver.findElement(By.xpath("//span[text()=View Product']"));
				//viewproducts.click();
				
				
				
				
				
				
				
				
				//WebElement viewproduct=driver.findElement(By.xpath("//span[text()='View Product']"));
			//	viewproduct.click();
				
				//WebElement cart=driver.findElement(By.xpath("//span[text()='Add to cart']"));
			
				

	}

}
