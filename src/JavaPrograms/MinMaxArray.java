package JavaPrograms;

public class MinMaxArray {

	public static void main(String[] args) {
		int arr[]= {10,20,30,5,98,25};
		int min=arr[0];
		int max = arr[0];
		
		for(int num:arr) {
			if(num<min) {min=num;}
			if(num>max) {max=num;}
		}
		
		System.out.println("minimum number: "+min);
		System.out.println("Max number: "+max);
		

	}

}
