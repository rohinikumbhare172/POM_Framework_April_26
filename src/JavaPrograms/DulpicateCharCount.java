package JavaPrograms;

import java.util.HashMap;

public class DulpicateCharCount {

	public static void main(String[] args) {
		String str="Rohini automation 25lpa";
		
		HashMap<Character,Integer> map= new HashMap<>();
		
		for(char c:str.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		
		}
		
		System.out.println(map);
		
		
		}

	}

