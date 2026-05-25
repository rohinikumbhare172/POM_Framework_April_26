package JAVA_Practice_Programs;

public class SQLDateExample {

	public static void main(String[] args) {
	long millis= System.currentTimeMillis();
	
	System.out.println(millis);
	
	long millis2=System.nanoTime();
	System.out.println(millis2);
	
	java.sql.Date date= new java.sql.Date(millis);
	System.out.println(date);

	java.sql.Date date2= new java.sql.Date(millis2);
	System.out.println(date2);
	}

}
