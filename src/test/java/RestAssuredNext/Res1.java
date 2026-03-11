package RestAssuredNext;

import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
class Res1
{
	
	@Test
	public void get()
	{
		
		given()
		
		.when()
		   .get("https://www.flipkart.com/")
		   
		 .then()
		    .statusCode(200)
		    
		    .log().all();
		
				
		
	}
}