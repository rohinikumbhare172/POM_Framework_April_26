package ExceptionHandling;

public class TestThrowException {

	private static void validate(int age) {
		
		if(age<18) 
			throw new  ArithmeticException(" Age is not valid ");
		else 
			System.out.println("Welcome to vote ");
	}
	
	public static void main(String args[]) {
		validate(23);
		System.out.println("Rest of the code");
	}

	}


