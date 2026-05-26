package JavaPrograms;

import java.util.Arrays;

public class ArraySort {

	public static void main(String[] args) {
		int[] numbers= {10,20,55,31,78,99,1,3,78};
		
		Arrays.sort(numbers);
		
		System.out.println("Sorted Array:" +Arrays.toString(numbers));

	}

}
