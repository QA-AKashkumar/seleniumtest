package Test;

import java.util.Arrays;

public class ArrayReverse {

	public static void main(String[] args) {
		
		
int [] array= {2,4,5,8,9,29,45,27,10};
		
		Arrays.sort(array);
		
		System.out.println(Arrays.toString(array));
		
		for( int i=array.length-1; i>=0; i--) {
			
			System.out.println(array[i]);
	}
		
		//print string value in array
		
		System.out.println("print string value");
			
	 String [] array2= {"akash", "vikash", "mohit", "devesh"};
	 
	 Arrays.sort(array2);
	 
	 System.out.println(Arrays.toString(array2));
	 
	 for(int i1=array2.length-1; i1>=0; i1--) {
		 System.out.println(array2[i1]);
	 }


	}

}
