package RestAssuredTests;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PResPostLead {
	
	
	@Test
	public void main()
	{
		
		
        RestAssured.baseURI = "https://serviceqa.ifaclick.com";
        
        HashMap<String, Object> body = new HashMap<>();
        
        body.put("fullName", "Punith ShettyR");
        body.put("email", "punithshetty300@gmail.com");
        body.put("assignedTo", "d1a3dd5a-7021-7069-c946-cb3de6e1e350");
        body.put("hof", true);
        body.put("source", "fe732761-c430-4117-a238-6081131b7f44");
        body.put("tag", "19f1268a-b746-4734-ae9e-a1166b45ac40");
		
		given().header("Authorization", "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6IjgzODZiNWY4LWMzZjgtNDU2Ny05NTkxLWE4MzZiZmI1OTI5YiIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzcwMTAyNTM2LCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzcwMTI0MTM2LCJpYXQiOjE3NzAxMDI1MzYsImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.EP7k2N8xGgRtMWtp_M0aeUM6qnvqoQYDq8GHK_XhOdKSmzfiGbFyvlLKv9Lgy5sZwAI7ozpw4RtP0g-baGSHEai_wqNNlBOW-v0HGLkMiH74NcHDL_glszSqovirgyLySgKO1Ure-kgGWpN2ajjnSuhgWoX68kdRgGUH3wkqwYvp5Q-KZU2gIte6_fJPc5IxYMufiqfDhP82WVIavOUwEa4w5h3zdtDAfJ1XvrC7b_yYs3KcD3fQ0rc03KyT3MEMXc6yJ2EM58pg1s1atEeG37OCIjYjgFA275lXDgu5PfTQLLimC6XJRNySMrzVz3TkYzfb11wh5JwZ9ncARFY97w")
	           .contentType("application/json")
	           .body(body)
	           
	     .when().post("/v1/profiles")      
	     
	     .then().log().all()
	            .statusCode(200);
	
	}

}
