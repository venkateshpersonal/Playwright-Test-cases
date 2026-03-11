package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Intvcrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			String s="automation";
			
			char []arr=s.toCharArray();
			
			LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
			
		
			for(char x:arr)
				
			{
				
				map.put(x, map.getOrDefault(x, 0)+1);
				
			}
			
			
			for(Entry<Character, Integer> entry:map.entrySet())
				
			{
				
				//System.out.println(entry.getKey()+"-"+entry.getValue());
				
				if(entry.getKey()>1)
				{
					
					System.out.println(entry.getValue());
				}
			}
			
	}

}
