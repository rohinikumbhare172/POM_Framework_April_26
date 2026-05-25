package accessModifiers;

public class Car {
	
	public String name;  //all
	
	String color;
	protected int licenseNumber;
    private int price; 

	public static void main(String[] args) {
		
		Car c=new Car();
		c.name="BMW";
		c.price=100;
		c.color="Red";
		c.licenseNumber=456456;

	}

}
