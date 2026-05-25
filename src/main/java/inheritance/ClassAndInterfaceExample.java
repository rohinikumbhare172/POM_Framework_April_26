package inheritance;

public class ClassAndInterfaceExample implements InterfacePrg1{

	public static void main(String[] args) {
		ClassAndInterfaceExample obj=new ClassAndInterfaceExample();
		obj.display();

	}

	@Override
	public void display() {
		System.out.println(language + " is awesome");
		
	}

}
