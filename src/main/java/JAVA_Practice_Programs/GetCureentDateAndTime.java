package JAVA_Practice_Programs;

import java.util.*;

public class GetCureentDateAndTime {

	public static void main(String[] args) {
		int day, month, year;
		int second,minute,hour;
		GregorianCalendar date = new GregorianCalendar();
		
		day=date.get(Calendar.DATE);
		month = date.get(Calendar.MONTH);
		year=date.get(Calendar.YEAR);
		
		second =date.get(Calendar.SECOND);
		minute=date.get(Calendar.MINUTE);
		hour=date.get(Calendar.HOUR);
		
		System.out.println("Current Date is: "+day+"/"+month+"/"+year);
		System.out.println("Current time is : "+hour+":" +minute+ ":" +second);
		
	}

}
