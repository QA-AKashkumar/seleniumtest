package testNg;

import org.testng.annotations.Test;

public class Priority {

	
		
		@Test(enabled=false)
		public void rishabh() {
			
			System.out.println("test");
			
		}
		
		@Test(priority=-5)
		public void sujeet() {
			
			System.out.println(" test2");
			
		}
		
		@Test(priority=-1,invocationCount =2)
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
		public void amaan() {
			
			System.out.println("after test");
			
		}
		@Test(priority=-18)
		public void akash() {
			
			System.out.println("After method");
			
			}
	 

	}

		

	
