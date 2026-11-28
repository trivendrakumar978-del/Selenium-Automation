package API_Testing;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;


import  io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test_GETmethod {

	@Test(enabled=false)
public void test01()
{
		
	Response res=RestAssured.get("https://reqres.in/api/users?page=2");
	System.out.println("actaulResponse code:"+res.getStatusCode());
	System.out.println("Response Body:"+res.getBody().asString());
	System.out.println("Response Time:"+res.getTime());
	System.out.println("Response Header:"+res.getHeader("Content-Type"));
	//validate Status Code
	int expectedStatusCode=200;
	int actualstatusCode=res.getStatusCode();
	Assert.assertEquals(actualstatusCode,expectedStatusCode);
}
	@Test
	public void test02()
	{
		
		//same test(test01) in BDD Format
		//given,when,then
		RestAssured.baseURI="https://reqres.in/api/users";
		
		RestAssured
		.given()
		      .queryParam("page", "2")
		.when()
		      .get()
		.then()
            .statusCode(200).log().all();
		
		
			
		
		
}
}