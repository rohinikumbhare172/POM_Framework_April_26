package JAVA_Practice_Programs;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		int c,n,array[];
		
		Scanner in=new Scanner (System.in);
		System.out.println("Enter number of elements");
		n=in.nextInt();
		array = new int[n];
		
		System.out.println("Enter "+n+ "integers");
		
		for(c= 0;c< n; c++)
			array[c] = in.nextInt();
		System.out.println("Enter value to find");
		
		in.close();
	}

}
