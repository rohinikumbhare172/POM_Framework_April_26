package StringProgram;

public class StringValue {
	    public static void main(String[] args) {
	        System.out.println("String program");
	        
	        String s1="HELLO";
	        String s2="HELLO";
	        String s3=new String();
	        s3="HELLO";
	        System.out.println(s1==s2);
	        System.out.println(s2==s3);
	        System.out.println(s1.equals(s3));
	        System.out.println(s2.equals(s3));
	        
	    }
	}


