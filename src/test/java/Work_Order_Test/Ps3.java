package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Ps3 {
	
	public static void main(String[] args) {
		
	
	
	String s="abhishekRaghav";
	
	char[]arr=s.toCharArray();
	
	LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
	
	for(char x:arr)
	{
	map.put(x, map.getOrDefault(x, 0)+1);
	
	}
	
	
	for(Entry<Character, Integer>  entry:map.entrySet())
	
	{
		
		System.out.println(entry.getKey()+"-"+entry.getValue());
		
	
		//scenario 2
//      if(entry.getValue()>1)
//      {
//    	  
//    	  System.out.println(entry.getKey());
//      }
		
}}
}