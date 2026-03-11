package Work_Order_Test;



import java.util.*;
import java.util.Map.Entry;

public class Pr4 {
	
	public static void main(String[]args)
	{
		
		String s="This is a testing .This is not a manul testing .This is an automation testing";
		
		String[] arr = s.split("[ .]");
		
		
		LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
		for(String x:arr)
			
		{
			map.put(x, map.getOrDefault(x, 0)+1);
		}
		
		for(Entry<String, Integer> entry:map.entrySet())
			
			
		{
			
			System.out.println(entry.getKey()+"-"+entry.getValue());
		}
	}

}
