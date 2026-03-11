package RestAssuredTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.File;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;


public class ResApiChaining2 {

	@Test
	public void mainT3()

	{
     	File file = new File("/home/venkatesh/eclipse-workspace/ProjectsATC/src/test/java/RestAssuredTests/ApiBody.json");
		Response postRes = given().header("content-type", "application/json")
				.body(file)

				.when().post("https://api.restful-api.dev/objects")


				.then().statusCode(200)
				.log().all()
				.extract().response();

		String iDData = postRes.jsonPath().getString("id");
		System.out.println("New id:"+ iDData);

		//second api extracting id and poassing it to next api

		Response getRes = given().header("content-type", "application/json")

				.pathParam("iDData", iDData)

				.when().get("https://api.restful-api.dev/objects/{iDData}")

				.then().statusCode(200)
				.log().all()
				.extract().response();

		//here under data we have cpu model, it should be in single quote and next to data space should be given just like how json body response present
		String cpuData = getRes.jsonPath().getString("data. 'CPU model'");

		System.out.println("cpu model name:"+cpuData);

		//		String Expected="intel prcoessor";
		//		
		//        Assert.assertEquals(cpuData, Expected, "not matched")		;


	}

}
