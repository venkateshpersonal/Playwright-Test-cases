package Work_Order_Test;
import com.aventstack.extentreports.gherkin.model.Given;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
//import static io.restassured.RestAssured.given;






public class Ress1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Response getReq = given().header("content-type", "application/json")
		
		.when().get("https://dummy.restapiexample.com/api/v1/employees")
		
		.then().log().all()
		       .statusCode(200)
		       .extract().response();
		
		
		String ename2 = getReq.jsonPath().getString("data.find{it.id==2}.employee_name");
		
		System.out.println("ename2"+ename2);
       
	}

}
