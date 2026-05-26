package JavaPrograms;

import java.util.Scanner;

public class CountCharacter {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String: ");
		
		String a=sc.nextLine();
		System.out.println(a);
		
		int b= a.length();
		System.out.println(b);
		sc.close();

	}

}
