package API_Testing;



import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;


public class CheckForValidResponse {
@Test(enabled=false)
public void GetSingleUser()
{
	//specify base URI
	RestAssured.baseURI="https://reqres.in/api/users/2";
	
	//Get Request specification of the request
	RequestSpecification requestSpec=RestAssured.given().log().all();
	
	//call get method OR sending request OR executes the API call.
	Response response=requestSpec.get();
	
	//Get response Code
int statusCode=response.getStatusCode();

//valid actual status code with expected

Assert.assertEquals(statusCode,200);
String statusLine=response.getStatusLine();
System.out.println("Status Line:"+statusLine);
Assert.assertEquals(statusLine, "HTTP/1.1 200 OK", "incorrect status line");
}
@Test(enabled=false)
public void GetSingleUserUsingValidatableResponse()
{
	//specify base URI
	RestAssured.baseURI="https://reqres.in/api/users/2";
	
	//Get Request specification of the request
	RequestSpecification requestSpec=RestAssured.given().log().all();
	
	//call get method OR sending request OR executes the API call.
	Response response=requestSpec.get();
	
	//Get response Code
int statusCode=response.getStatusCode();
                      
// In RestAssure For Validating we can Use ValidatableResponse Class

ValidatableResponse validateRes=response.then();

//status code
validateRes.statusCode(200);

//Status Line
validateRes.statusLine("HTTP/1.1 200 OK");
}


// In BDD Style
@Test
public void GetSingleUser_BDDStyle()
{
	RestAssured.given()
	
	.when().get("https://reqres.in/api/users/2")
	
	.then().statusCode(200).statusLine("HTTP/1.1 200 OK");
	
	
}
}



































