package Work_Order_Test;

import java.util.Arrays;

public class Ps4 {
	
	
	public static void main(String[] args) {
		
		//anagram
		
		String s1="LISTEN";
		String s2="SILENT";
		
		if(s1.length()!=s2.length())
		
		{
			
			System.out.println("not an anagrm");
		}
		
		else {
			
			char []arr1=s1.toCharArray();
			
			char []arr2=s2.toCharArray();
			
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			
			if(Arrays.equals(arr1, arr2))
				
			{
				
				System.out.println("Anagram");
			}
			else {
			System.out.println("still not an anagram");
			
		}
	}
	

}}
