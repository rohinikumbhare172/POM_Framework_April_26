package JavaPrograms;

public class ReverserStringWOStringBuilder {

	public static void main(String[] args) {
		String str="Automation Rohini";
		String rev="";
		System.out.println(str);
		for(int i= str.length()-1;i>=0;i--)
		{
			rev+=str.charAt(i);
		}
		System.out.println(rev);
		
	}
	

}
