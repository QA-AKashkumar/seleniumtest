package testNg;

import org.testng.annotations.Test;

public class DependsonMethod {
	
	

	
	@Test
	public void rishabh() {
		
		System.out.println("test");
		
	}
	
	@Test
	public void sujeet() {
		
		System.out.println(" test2");
		
	}
	
	@Test(dependsOnMethods="rishabh")
	public void aryan() {
		
		System.out.println("before suite");
		
	}
	@Test
	public void sanchit() {
		
		System.out.println("before class");
		
	}
	@Test
	public void sushmita() {
		
		System.out.println("before method");
		
	}
	
	
		@Test
	public void akash() {
		
		System.out.println("After method");
		
		}
 


}
