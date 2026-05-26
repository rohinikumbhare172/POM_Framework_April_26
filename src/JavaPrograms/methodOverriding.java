package JavaPrograms;


class Bank{
	int getRateOfInterest(int a) {
		System.out.println("This is Bank class");
		
		return 0;}
}

class SBI extends Bank{
	int getRateOfInterest() {
		System.out.println("SBI class");
		return 8;}
}

class ICICI extends Bank {
	int getRateOfInterest() {
		System.out.println("ICICI Class");
		return 7;}
}

class AXIS extends Bank{
	int getRateOfInterest() {
		System.out.println("AXIS Class");
		return 9;}
}

public class methodOverriding {

	public static void main(String[] args) {
		SBI s=new SBI();
		int i=s.getRateOfInterest(10);
		System.out.println(i);
		

	}

}
