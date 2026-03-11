package RestAssuredTests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class Res1 {



	@Test
	public void getHttps()
	{
		given()
		.header("Authorization", "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6ImQ5NmUxZTcyLWZhYWEtNDU3My05NmEyLThjYzUwYmJjM2VkOCIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzYwMDE1MzQ4LCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzYwMDM2OTQ4LCJpYXQiOjE3NjAwMTUzNDgsImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.a2GG1bLhW5OXiKBvOttWkHflYCEdXRGkIlrohQ_vbx9gYMngGmL0g8q2aSLGU7ClwK9-gAcgvplq2pA2Qj4ZNAzPj9F2Pz5ee-hLvD6GB-fmPgqM4nNHdnDp5Z_etrl0pBDOv_4Dp9ulWFfMG5KTTFBb_KyHl3HyMTDnJsZgaLy-XiL_d5YYeCiEYjgwPHwLgHSivy6kgMlKFYJ87aNpavfs22vCQ-bZaQ5xcMBtGA1h3ERzmKxxq9KQIsglxtF_8j2QvMire00mlOvUifioRpkY4gpPcV38t2R0nvnCnXLFtjLiw6TImJNCQG7AyvlJ694Z1fZsukNGYRFLLC0N3A")

		.when()
		.get("https://serviceqa.ifaclick.com/v1/sources")

		// .get("https://serviceqa.ifaclick.com/v1/tasks/523230e8-c3d1-48bd-b6cb-28157c7c1903\n"
		//		+ "")

		.then()
		.statusCode(200)
		// .body("page",equalTo(2))
		.log().all();

	}
}