package DynamicArrays;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		//ArrayList -- default class n java
		//order based collection-it maintains the index
		ArrayList ar=new ArrayList();
		System.out.println(ar.size()); //0
		
		ar.add(100); //0
		ar.add(200); //1
		
		System.out.println(ar.size()); //2
		ar.add(300);
		ar.add(400);
		
		System.out.println(ar.size()); //4
		System.out.println(ar.get(0));
		// System.out.println(ar.get(4)); //IOB
		
		ar.add(4,200);
		System.out.println(ar.get(4)); //200
		
		System.out.println(ar);
		
		ar.set(0, 34);
		System.out.println(ar);
		
		ar.remove(0);
		
		ar.add("add");
		System.out.println(ar);
		
		
		
		
	}

}
