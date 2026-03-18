package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.TreeSet;

public class S2 {

	
	    public static void main(String[] args) {

	        String s = "krishna is great";
	        String words[] = s.split(" ");

	        for(String w : words)
	        {
	            String rev="";
	            for(int i=w.length()-1;i>=0;i--)
	            {
	                rev = rev + w.charAt(i);
	            }
	            System.out.print(rev + " ");
	        }
	    }
	
		
		

String s="Krishna is great";	
		
		String arr[]=s.split(" ");
		
		for(String x:arr)	
		{
				String rev="";
			for(int i=x.length()-1;i>=0;i--)			
			{
				rev=rev+s.charAt(i);
			}
			System.out.println(rev+" ");
		}
		
	
		
		
	
	
}
