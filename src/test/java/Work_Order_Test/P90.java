package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class P90 {

	
	
	public static void main(String[] args) {
		
		
		String s="i am a tester i am not a manula tester i am an automation tester";
		
		String[] arr = s.split(" ");
		
		
		
		LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
				
		
		for(String x:arr)
			
			
		{
			map.put(x, map.getOrDefault(x, 0)+1);
		}
				
		for(Entry<String, Integer> dataEntry:map.entrySet())
			
		{
			
			//System.out.println(dataEntry.getKey()+"-"+dataEntry.getValue());
			
			
			if(dataEntry.getValue()>1)
				
			{
				
				System.out.println(dataEntry.getKey());
			}
			
			
		}
	}
}
