package API_Testing;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class ValidateJSONresponseBody {
	@Test
public void UserListresponseBody()
{	//https://reqres.in/api/users?page=2
		
	//Get Request Specification Response
RequestSpecification requestSpec=RestAssured.given();

//Specify base URI and Base Path
requestSpec.baseUri("https://reqres.in");
requestSpec.basePath("/api/users?page=2");

//Create get Request 
Response response=requestSpec.get();


ResponseBody responseBody=response.getBody();

	String responseString=responseBody.asString();
	System.out.println("Response Body:"+responseString);
}
}
