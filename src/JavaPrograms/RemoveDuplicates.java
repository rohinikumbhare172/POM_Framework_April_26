package JavaPrograms;

import java.util.HashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,4,8,8};
		HashSet<Integer> set= new HashSet<>();
		
		//Hash Set can not have duplicate value
		for(int num:arr) {
			set.add(num);
		}
		
		System.out.println(set);
	}
 
}

