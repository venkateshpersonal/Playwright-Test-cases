package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

import lombok.var;

public class PoM1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s="venkatesh";
		
		char[]arr=s.toCharArray();
		
		
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
		
		for(char x:arr)
		{
			
			map.put(x, map.getOrDefault(x, 0)+1);
		}
		
		
		for(Entry<Character, Integer> entry:map.entrySet())
		{
			
			if(entry.getValue()>1)
			{
				System.out.println(entry.getKey());
			}
		}
	}

}
