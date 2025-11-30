package Test;

public class Lowercase {

	public static void main(String[] args) {
		
		String value=("HellO AkasH  678@#");
		
		
		
	//	for (int i1=0;i1<=value.length()-1; i1++) {
		//	char ch1=value.charAt(i1);
			
		for(char ch:value.toCharArray())	
			if(Character.isLowerCase(ch)) {
				
				System.out.println(ch);


			}
		}

	}

