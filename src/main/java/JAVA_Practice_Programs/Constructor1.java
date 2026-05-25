package JAVA_Practice_Programs;

public class Constructor1 {

	Constructor1(){
		 
		System.out.println("Default Constructor");
		System.out.println("No need to call Default Constructor in main method");
	}
	void method1(){
		System.out.println("calling this method using constructor");
	};
	
	public static void main(String[] args) {
		Constructor1 h=new Constructor1();
		h.method1();
//No need to call Default Constructor in main method 
	}

}
