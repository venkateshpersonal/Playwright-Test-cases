package Tests;

import java.util.HashMap;

public class Class2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//int count=0;
		String S="Venkatesh";
		
		
		String rev="";
		
		for(int i=S.length()-1;i>=0;i--)
			
		{
			
			rev= rev+S.charAt(i);
			
			
		}
		System.out.println(rev);
		
		
		if(S.equals(rev))
			
		{
			
			System.out.println("palindrome");
		}
		
		else {
			
			System.out.println("Not a palindrome");
		}
		
		
		

	}

}
