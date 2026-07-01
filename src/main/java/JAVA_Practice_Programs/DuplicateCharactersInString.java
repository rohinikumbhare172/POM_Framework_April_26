package JAVA_Practice_Programs;

import java.util.Scanner;

public class DuplicateCharactersInString {

	public static void main(String[] args) {
		Scanner str1=new Scanner(System.in);
		String str2=str1.nextLine();
		System.out.println("String is :" +str2);
		
		String str=str2.toLowerCase();
		
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j))
					System.out.println(str.charAt(i));
			}
			
			
		}

	}

}
