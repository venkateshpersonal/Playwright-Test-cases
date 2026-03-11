package RestAssuredTests;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;


public class ResPracticeflip {
	
	
//	@Test
//	public void maint()
	
	public static void main(String[] args) {
		
	
	{
		
		Response getresponse = given().header("content-type", "application/json")
		       
		
		
		.when().get("https://api.restful-api.dev/objects")
		
		.then().statusCode(200)
		       .log().all()
		       
		       .extract().response();
		
		       
		//Extracting data from json xapth if it has mutiple data like id=1, 2,3....
		
		//String color = getresponse.jsonPath().getString("find { it.id == '2' }.name");
		
		
		
		String IndColor = getresponse.jsonPath().getString("find{it.id=='9'}.data.Color");
		
		//System.out.println(color);
		
		System.out.println("Ind color:"+IndColor);
		
	}
	
	
	}

}
