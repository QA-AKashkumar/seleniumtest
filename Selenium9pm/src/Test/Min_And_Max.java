package Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Min_And_Max {

	public static void main(String[] args) {
		
		
		int [] a= {2,3,5,8,9,29,76,-28,90,-2,56,34};
		
		Arrays.sort(a);
		
		
		List<Integer> ak= new ArrayList<Integer>(Arrays.asList(2,3,5,8,9,29,76,-28,90,-2,56,34));
		
		
		System.out.println(Collections.min(ak));
		
		System.out.println(Collections.max(ak));
       
	}

}
