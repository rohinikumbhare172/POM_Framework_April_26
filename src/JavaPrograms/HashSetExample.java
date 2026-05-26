package JavaPrograms;

import java.util.HashSet;

public class HashSetExample {

	public static void main(String[] args) {
		
		HashSet<Integer> element= new HashSet<>();
		element.add(10);
		element.add(20);
		
		//HashSet Does not contain duplicates
		element.add(20);
		
		System.out.println(element.size());
		System.out.println(element.toString());
		
		System.out.println(element);

	}

}
