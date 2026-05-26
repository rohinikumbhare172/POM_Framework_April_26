package JAVA_Practice_Programs;

public class ConstructorExample {

	ConstructorExample(){
		System.out.println("this is no-arg constructor");
		int age=10;
		String name="rohini";
		int employee_Id=102121;
				
	}
	
	ConstructorExample(int age,String nmae,int employee){
		System.out.println("this as Arg constructor");
		int age1=20;
		String name="rohini_kumbhare";
		int employee_Id=122121;
	}
	void display() { 
		int age = 30;
		String name="mmm";
		int employee_Id=23132;
	System.out.println("display method: Age " +age + " Name "+name+ " Employee_Id " +employee_Id);
	}
	
	public static void main(String[] args) {
		ConstructorExample cs=new ConstructorExample(10,"20",31251);
		cs.display();
		cs.display();

	}

}
