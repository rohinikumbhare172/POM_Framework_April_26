package MapConcept;

import java.util.*;

public class GeeksHashMap {

	public static void main(String[] args) {
		Map<Integer, String> hm1 =new HashMap<Integer, String>();
		hm1.put(100, "Rohini");
		hm1.put(new Integer(2), "ashwini");
		hm1.put(new Integer(30),"vilas");
		
        System.out.println("initial map"+hm1);
        
        hm1.put(5, "vgrt");
        System.out.println("Updated map"+hm1);
        
        //Removing Element
        
        hm1.remove(5);
        
        System.out.println("After removing"+hm1);
	
	}

}
