package RestAssuredTests;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

public class ResApichaining {

	
	@Test
	public void mainT2()
	{
		
		
		Response getRes = given().header("content-type", "application/json")
				
				            
		.when().get("https://api.restful-api.dev/objects")
		
		.then().log().all()
		       .statusCode(200)
		       .extract().response();
		
		
		//I should extract 3rd id data
		String idData = getRes.jsonPath().getString("find{it.id=='3'}.data.color");
		
		
		
		System.out.println("dataId:"+idData);
		//to verify the response we should use assert class
		
	//	Assert.assertEquals(idData, "3", "do not match");
		
		
//		//second api---use idData extracted in second apin as path pram
//		
//		given().contentType("application/json")
//		
//		       .pathParam("idData", idData)
//		
//		       .when().get("https://api.restful-api.dev/objects/{idData}")
//		       .then().statusCode(200)
//		       .log().all();
		       
	}
}
