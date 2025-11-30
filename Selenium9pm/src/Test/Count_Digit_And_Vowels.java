package Test;

public class Count_Digit_And_Vowels {

	public static void main(String[] args) {
		
		String str="ak34as56h78eu01ma76i54o";
		
		
		
	    int count=0;
		
		for(char ch:str.toCharArray()){

			
			if(Character.isDigit(ch)) {
				count++;
				
				
			}
		}		
		System.out.println(count);
		
		
		System.out.println("print alphabet value");
		
	int count1=0;
		
		
		for(char ch:str.toCharArray()){
			
		if	(Character.isAlphabetic(ch)) {
			
			count1++;
		}

		}
		System.out.println(count1);
		
		System.out.println("print vowel value");
		
		int count2=0;
		
		
		for(char ch1:str.toCharArray()){

			if(ch1== 'a' || ch1 == 'e' || ch1== 'i' || ch1== 'o' || ch1== 'u') {
			
			
				count2++;
			}
			
		}
		System.out.println(count2);
		
	}

      
	}


