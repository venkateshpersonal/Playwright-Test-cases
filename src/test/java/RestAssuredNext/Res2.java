package RestAssuredNext;

import org.testng.annotations.Test;




public class Res2 {
	
	@Test
	public void getHttps()
	{
		given()
		
		.when()
		   .get("https://reqres.in/api/users?page=2")
		   
		 .then()
		    .statusCode(200)
		    .log().all();

}

}

