package RestAssuredTests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;

import io.restassured.http.Header;

import static io.restassured.RestAssured.given;

import javax.annotation.meta.When;

public class Res3 {
	
	String token = "Bearer eyJraWQiOiJ1OFc5RTM0MllCZytyR0IwXC9TdThYXC93alVaT25zNlN3dEU5R0t3MGJSYlU9IiwiYWxnIjoiUlMyNTYifQ.eyJzdWIiOiJkMWEzZGQ1YS03MDIxLTcwNjktYzk0Ni1jYjNkZTZlMWUzNTAiLCJlbWFpbF92ZXJpZmllZCI6dHJ1ZSwiaXNzIjoiaHR0cHM6XC9cL2NvZ25pdG8taWRwLmFwLXNvdXRoLTEuYW1hem9uYXdzLmNvbVwvYXAtc291dGgtMV9ZeWdlV3g4ekQiLCJjdXN0b206b3JnX2lkIjoiYjUzZWQyNjgtNjRiOC00ZWU5LThkN2QtYjNmMGM5Yjc2MmFlIiwiY29nbml0bzp1c2VybmFtZSI6ImQxYTNkZDVhLTcwMjEtNzA2OS1jOTQ2LWNiM2RlNmUxZTM1MCIsImN1c3RvbTpSb2xlIjoiQWRtaW4iLCJnaXZlbl9uYW1lIjoiVmVua2F0ZXNoIiwiYXVkIjoiMXBuazFzMmE0bnFmbzAwc2U1NHFxcDE2NXMiLCJldmVudF9pZCI6IjI3MmFmODNkLTk1YWEtNDFkMS1hMzZmLTE3NmQzNzY2M2VhMyIsInRva2VuX3VzZSI6ImlkIiwiYXV0aF90aW1lIjoxNzY4Nzk5NjUyLCJwaG9uZV9udW1iZXIiOiIrOTE5NDQ5OTUwNzk5IiwiZXhwIjoxNzY4ODIxMjUyLCJpYXQiOjE3Njg3OTk2NTIsImZhbWlseV9uYW1lIjoiUHJhc2FkIEQgUiIsImVtYWlsIjoidmVua2F0ZXNoLnByYXNhZEB0ZWNoY2Fub3B5LmNvbSJ9.gynd1hcQCV32aTxwjLfxjrtTE7dm2M5gFXrWEk1SDf6dwF1APYPKVy2aaU-_UTI5d-9NWGAPE2escWxd70ttfp3vKSAEDPa6pZlgc3anUzFsXLhVs3Y7A1i5kNdyanJWkpT2pZJGRn66zKpvFPZ5wo3aeb1ez6N9YP8d2MuK0croN9emvvGcQESl3c4-I9_rMRbo-oBEwI0fxNL5Y4mvSZns3lmdvbFvTom0JxSsx1ijZQf3wogWc9sa8lKE__6XymhOZG7vuCc5zd0qRx6zjRpTmgSUZePGa-Rhx0UYqJ--jZXDvbuGsgrizoBaFRcOKXE4ebc4Z_n0mL537W9bCg";

    @Test
    public void createLead() {

        String Reqbody = "{\n" +
                "  \"assignedTo\": \"d13add5a-7021-7069-c946-cb3de6e1e350\",\n" +
                "  \"email\": \"testlead11@gmail.com\",\n" +
                "  \"fullName\": \"Krishna Roy\",\n" +
                "  \"hof\": true,\n" +
                "  \"mobile\": null,\n" +
                "  \"phoneNumber\": null,\n" +
                "  \"source\": \"fe732761-c430-4117-a238-6081131b7f44\",\n" +
                "  \"tag\": \"19f1268a-b746-4734-ae9e-a1166b45ac40\"\n" +
                "}";

        given()
            .header("Authorization", "Bearer " + token)
            .contentType("application/json")
            .body(Reqbody)
        .when()
            .post("https://serviceqa.ifaclick.com/v1/leads")
        .then()
            .statusCode(201)
            .log().all();
    }
}