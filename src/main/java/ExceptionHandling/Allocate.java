package ExceptionHandling;

public class Allocate {

	public static void main(String[] args) {
		try {
			long data[]=new long[100000000];
			System.out.println("Entered Data: "+ data);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("finally block will run always");
		}
	}

}
