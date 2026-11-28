package learning;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class API_Testing1 {

	//https://reqres.in/api/users/2
	@Test
	void testcase01() {
		Response res=RestAssured.get("https://reqres.in/api/users/2");
		System.out.println("Response is :"+res.asString());
		System.out.println("Response Code is:"+res.getStatusCode());

	}
}
 