package JavaPrograms;

import java.util.Scanner;

public class findvowels {
	
	    public static void main(String[] args) {
	       Scanner sc=new Scanner(System.in);
	       System.out.println("Enter a string");
	    
	       String sc2=sc.nextLine();
	       String sc1=sc2.toLowerCase();
	       int count=0;
	      for(int i=0;i<sc1.length();i++){
	          char ch= sc1.charAt(i);
	          if(ch=='a'||ch== 'e'||ch=='i'|| ch=='o'||ch =='u')
	          {
	              System.out.print(" "+ch);
	            count++;
	          }
	     
	      }
	      System.out.println(" total vowels found: "+count);
	}

}
