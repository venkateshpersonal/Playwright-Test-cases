package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

import org.testng.annotations.Test;

import lombok.var;

public class P89 {
	
public static void main(String[] args) {
	
	int no=13;
	int count=0;
	
	for(int i=1;i<=no;i++)
		
	{
		
		if(no%i==0)
		{
			
			count++;
		}
	}
	if(count==2)
	{
		
		System.out.println("prime number");
	}
	
	
}}
