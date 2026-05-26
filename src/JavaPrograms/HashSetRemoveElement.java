package JavaPrograms;

import java.util.HashSet;

public class HashSetRemoveElement {

	public static void main(String[] args) {
		
		HashSet <Integer> element=new HashSet<>();
		element.add(120);
		element.add(100);
		element.add(55);
		element.add(4);
		element.add(23);
		element.add(65);
		element.add(2);
		System.out.println(element);
		
		boolean e3=element.remove(5);
		System.out.println(e3);
		System.out.println(element);
		
		boolean element1= element.remove(2);
		
		System.out.println(element1);
		System.out.println(element);

	}

}
