package Test;

import java.util.Arrays;

public class Arraycopy_and_Compare {

	public static void main(String[] args) {
		
		int [] a= {4,5,8,9,23,45,1,67,85};
		
		Arrays.sort(a);
		
		System.out.println(Arrays.toString(a));
		
		int [] b=a.clone();
		
		System.out.println(Arrays.toString(b));
		
	// compare array a,b	
		if(Arrays.equals(a, b)){
			System.out.println("equal");
			
			
		}else {
			System.out.println("not equal");
		}
}

}
