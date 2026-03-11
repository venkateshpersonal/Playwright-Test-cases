


package RestAssuredTests;


import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;


import java.io.File;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class ResPostExtractUse {

	@Test
	public void main() {

		//post req
		System.out.println("1st api post req");

		File file = new File("src/test/resources/TestResourceCreateLead.json");

		Response postresponse = given()
							
				.header("Authorization", "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6ImRlODVjMDIxLTI4YzgtNDFmZC04NGE2LTJiYWJlZWI2ZmUwNiIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzcwMTg5MzE5LCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzcwMjEwOTE5LCJpYXQiOjE3NzAxODkzMTksImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.qUNnOTbH9pKNevFcpWp2DwSfudOxo_TvoE7Yjtr4ak4oHmH1svwMKZRWioLcVLl8ih6DBGu-lU8IyTkwAQILts2FWEzcE9FrHmuPpd1WTIkGNbQRV8GUAq8BftdWbAatTomE70xeWxzHmgj3pgJOZD28W8lombLLPB-N0GRuVlK06QfC0rUkkpNeyGXRJIRI_YeTD3v6X_H2oCO4Ro5Jg6Ax_-45UORUUco33UeH67V4-ng0dvNfwxGXj-U-39Y-m_Lnl4o2HbV7HZJH5oE8y_PXYQo6qJ7CXzdioHpQxCn0GijrNldwnPF-YGrNWljBLbrfjeA6k9UeWH9K-c1kIg")
                .header("content-Type", "application/json")
				.body(file)

				.when()
				.post("https://serviceqa.ifaclick.com/v1/profiles")

				.then()
				.log().all()
				.statusCode(200)
				.extract().response();
		//  Extract value
		String orgId = postresponse.jsonPath().getString("data.orgId");
		String message = postresponse.jsonPath().getString("message");


		String profileId=postresponse.jsonPath().getString("data.profileId");

		System.out.println("Org ID is: " + orgId);
		System.out.println("message:"+ message);
		System.out.println("profileId:"+ profileId);

		//fetch /click lead by using profile id from previous response
		System.out.println("2nd api Get lead details");

		Response getResponse = given().header("Authorization" ,"Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6ImRlODVjMDIxLTI4YzgtNDFmZC04NGE2LTJiYWJlZWI2ZmUwNiIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzcwMTg5MzE5LCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzcwMjEwOTE5LCJpYXQiOjE3NzAxODkzMTksImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.qUNnOTbH9pKNevFcpWp2DwSfudOxo_TvoE7Yjtr4ak4oHmH1svwMKZRWioLcVLl8ih6DBGu-lU8IyTkwAQILts2FWEzcE9FrHmuPpd1WTIkGNbQRV8GUAq8BftdWbAatTomE70xeWxzHmgj3pgJOZD28W8lombLLPB-N0GRuVlK06QfC0rUkkpNeyGXRJIRI_YeTD3v6X_H2oCO4Ro5Jg6Ax_-45UORUUco33UeH67V4-ng0dvNfwxGXj-U-39Y-m_Lnl4o2HbV7HZJH5oE8y_PXYQo6qJ7CXzdioHpQxCn0GijrNldwnPF-YGrNWljBLbrfjeA6k9UeWH9K-c1kIg")
				.header("content-type", "application/json")
				.pathParam("id", profileId)

				.when().get("https://serviceqa.ifaclick.com/v1/profiles/{id}")

				.then().statusCode(200)
				.log().all()
				.extract().response();

		String fullname=getResponse.jsonPath().getString("data.fullName");

		String taglabel = getResponse.jsonPath().getString("tag.label");

		System.out.println("full name:"+fullname);

		System.out.println("tag label:"+ taglabel);





	}
}


