package JAVA_Practice_Programs;

public class Reverse_String2 {
	
	
	public static void main(String[] args) {
		String str= "Automation testing";
		String rev="";
		
		for(int i=str.length()-1;i>0;i--) {
			rev=rev+str.charAt(i);
		} 
		
		System.out.println("Reverse String :" +rev);
		
	}

}
