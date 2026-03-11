package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class InteQ {
	
	
	public static void main(String[] args) {
		
		String s="automation";
		
		
		char[]arr=s.toCharArray();
		
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
		
		for(char x:arr)
		{
			
			map.put(x, map.getOrDefault(x, 0)+1);
		}
		
		for(Entry<Character, Integer> Entry:map.entrySet())
		{
			System.out.println(Entry.getKey()+"-"+Entry.getValue());
		}
	}

}
