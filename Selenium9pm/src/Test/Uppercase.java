package Test;

public class Uppercase {

	public static void main(String[] args) {
		
		
		String value="HellO AkasH  678@#";
		
	
	//    int count=0;        
	//	for (int i=0;i<value.length()-1; i++) {
		for(char ch:value.toCharArray()){
			
			
			if(Character.isUpperCase(ch)) {
				
		//	count++;
			
			System.out.println(ch);
				
			}
			
		}
		//System.out.println(count);
			
			}	
		}	
		
	

