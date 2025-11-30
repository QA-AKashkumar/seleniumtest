package Test;

import java.util.Arrays;

public class Sum_And_Average_of_an_Array {

	public static void main(String[] args) {
		
		
		int [] array= {1,8,6,8,4,9,4,3,90,87,56,23,-6,-8,-4,34,67};
		
		Arrays.sort(array);
		
		System.out.println(Arrays.toString(array));
		
		int sum=0;
		
		for (int num : array) {
		    sum += num;
		    
		}
		  System.out.println(sum);
		
		System.out.println("print average of given array");
		double average = (double) sum / array.length;
		System.out.println(average);

		
	/*	int sum=0;
		
		for(int i=1; i<=array.length; i++) {
			
			sum=sum+array[i];
			
			System.out.println(sum);
			
		}*/

	}

}
