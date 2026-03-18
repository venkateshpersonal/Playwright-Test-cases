package Work_Order_Test;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class P90 {

	
	
	public static void main(String[] args) {
		
		
		String s1="silent";
		String s2="listen";
		
		if(s1.length()!=s2.length())
		{
			
			System.out.println("not anagram");
		}

		
		char arr1[]=s1.toCharArray();
		
		char[]arr2=s2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		
		if(Arrays.equals(arr1, arr2))
		{
			System.out.println("it is an anagram");
		}
		
		else
		{
			
			System.out.println("not an anagram");
		}
		
		
	}
}
