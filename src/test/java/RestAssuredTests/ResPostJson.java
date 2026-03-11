
package RestAssuredTests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class ResPostJson {
	
	
	@Test
    public void createProfile() {

        RestAssured.baseURI = "https://serviceqa.ifaclick.com";

       File file = new File("src/test/java/RestAssuredTests/createprofile.json");

         Response getreq = given()
            .header("Authorization", "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6IjE3MmE4MDQ5LWVjOGUtNDVhYy04NzYxLTQ0MGMxZGRiYTZhMCIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzcxMzI5MzQ2LCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzcxMzUwOTQ2LCJpYXQiOjE3NzEzMjkzNDYsImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.XM_pJSpTvDrh-Obn_-T2POG2I9WX9625RubM0lyeMD8QRiyy2396qha2MyJvGi6J8YHNidd1LacgId2kS79uoPRhYMYO7jjrYaJVdfEYtIDIxLUQGoMAFnjGvdGXk0TBiObWbypbPRe9Zyrjjb2zETVn_iW8W1vF8GI7pJextgBnxYdqKpC7NikcHad-wpaIjNALQV7_bIzpxlshs3Qv5C6zMYhZtjovcNM4fxaPMN9f7BiFXweH3NMitTKRkrhsjZ052LzJ5uqhI8zXtv_NUrO278k0esjwfy1g068WmZOEEF_ViEnX0DyMWerzEchS_Jo_pujfY7s_mlShR1-vpw")
            .header("content-Type", "application/json")
            .body(file)

        .when()
            .post("/v1/profiles")

        .then()
            .log().all()   // prints full response (VERY useful while learning)
            .statusCode(200)  // change to 200 if your API returns 200
            .extract().response();
         
        String emailData = getreq.jsonPath().getString("data.email");
        
        System.out.println("email:"+ emailData);
        
    }
}
	


