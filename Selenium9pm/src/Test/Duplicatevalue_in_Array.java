package Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Duplicatevalue_in_Array {

	public static void main(String[] args) {
		
		int [] a= {3,4,5,6,2,5,3,4,8,9,1,76,45};
		
		Arrays.sort(a);
		
		
		for (int i = 1; i <a.length; i++) {
		    if (a[i] == a[i - 1]) {
		        System.out.println( a[i]);
		    }
		    
		}
	/*	Set<Integer> original= new HashSet<Integer>();
		Set<Integer> duplicate= new HashSet<Integer>();
		
		for(int array:a) {
			if(!original.add(array)) {
				duplicate.add(array);
				
				System.out.println( duplicate);*/
				
				
			//}
			
			
	//	}
	}

}
