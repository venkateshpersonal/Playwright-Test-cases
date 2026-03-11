package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Set;

import com.aventstack.extentreports.gherkin.model.Given;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class Tc31 {
	
	public static void main(String[] args) {
		
	
//		Create a Map<String, String> for Expected Data: {"ID": "101", "Status": "Active"}
//
//		Create a second Map for Actual Data: {"ID": "101", "Status": "Closed"}
//
//		Task: Write a function that iterates through the maps and prints only the keys where the values do NOT match.
//
//		Constraint: Do not convert the maps to Strings. You must iterate.
		
		
		
		LinkedHashMap<String, String> map1 = new LinkedHashMap<>();
		
		map1.put("ID", "101");
		
		map1.put("Status", "Active");
		
		System.out.println("map1:"+map1);
		
		LinkedHashMap<String,String> map2 = new LinkedHashMap<>();
		
		map2.put("ID", "101");
		map2.put("Status", "Closed");
		
		System.out.println("map 2:"+map2);
		
		
		Set<Entry<String, String>> m2 = map2.entrySet();
		
		
		
		
			
		}
		 
		
		
		
		
		
		
		
		
	}
		
	
	}


