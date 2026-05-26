package Collection_Programs;

import java.util.Hashtable;
import java.util.Map;

public class Hashtable_addvalues {

	public static void main(String[] args) {
		Hashtable<Integer,String> sc=new Hashtable<Integer,String>();
		sc.put(10,"ROHINI");
		sc.put(50, "Vilas");
		sc.put(20,"Mane" );
		sc.put(30,"ROHIT");
		
		for(Map.Entry<Integer, String > J: sc.entrySet())
			System.out.println(J.getKey()+ " "+J.getValue());
		
	}
}

