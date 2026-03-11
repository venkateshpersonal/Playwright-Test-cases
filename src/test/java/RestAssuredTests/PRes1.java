package RestAssuredTests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;


import org.testng.annotations.Test;

public class PRes1 {
	
	
	@Test
	public void main()
	{
		
		given().header("Authorization", "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6ImY4MWEwMWNmLTFkNjEtNDQwZS1hODBhLWM0Y2JjNWE4MGVmNiIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzcwMTAzMDgyLCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzcwMTI0NjgyLCJpYXQiOjE3NzAxMDMwODIsImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.eehghkODRC0B1-KqUYyzJneYpVLDsj0nPwBavgf9BEebUj3s6rWpqpkOFsD_A4Yd86dI_dw7rIRffeg-1pAPGftQC2JLSWwXw0L0ph9R-ESa9VqJ89mfvro4TREMuTwyPSMXUfx1nr8eYixgAkCTCI5e8MjACBBVXJ2VtuQJs7ZE4W4Pwdev51mIn7dTRmVjKM091ViOrqx6iktRfZQQ2wXN67yx4LPQ4YHthjV_odVcxS4BM1YdFQpJelbinS3_TVgGBKegs3SL-WokNDeD3tzfap9TsozSqozZh2Qsxa1cEaYxyokaWUqCYLL1fedQZ_uUJ9C3jjPq_l6Z4ewJog")
		
		.when().get("https://serviceqa.ifaclick.com/v1/tags")
		
		.then().log().all()
		      .statusCode(200)
		      .extract().path("id");
		
		
		
		  
		
		System.out.println(id);
		
		
		
		      
	}

}
