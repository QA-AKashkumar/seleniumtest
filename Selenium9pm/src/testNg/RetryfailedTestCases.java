package testNg;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryfailedTestCases {
	
	
@Test(retryAnalyzer=RetryFailedCases2.class)
	
	public void TC1() throws Exception{
		System.out.println("1");
		Assert.assertEquals(false, true);
		
	}
	@Test

	public void TC2() throws Exception{
		System.out.println("2");

		
}
	
	@Test(retryAnalyzer=RetryFailedCases2.class)
	public void TC3() throws Exception{
		System.out.println("3");
		Assert.assertEquals(false,true);
		
}
	@Test
	
	public void TC4() throws Exception{
		System.out.println("4");
		
	}
	@Test
	
	public void TC5() throws Exception{
		System.out.println("5");

		
	}
	

}
