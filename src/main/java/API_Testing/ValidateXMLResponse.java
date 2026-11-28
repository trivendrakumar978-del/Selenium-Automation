package API_Testing;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;


public class ValidateXMLResponse {
	
	
@Test(enabled=false)
public void GetData()
{
	//Create Request Speification
		RequestSpecification requestSpec=RestAssured.given();
		//Specify URL
		requestSpec.basePath("v2/pet");
		requestSpec.baseUri("https://petstore.swagger.io");
		
		//Specify Headers
		
		//requestSpec.header("accept","application/json");
		//requestSpec.header("Content-Type","application/json");
		
		//In XML form
		
	requestSpec.header("accept","application/xml");
	requestSpec.header("Content-Type","application/xml");
	//Specify JSONData
	//requestSpec.body(jsonData);
	//Specify XML Body
	requestSpec.body("xmlRequestBody");
	//Performing POST Request
	Response response=requestSpec.post();
	response.prettyPrint();
	int ResponseCode=response.statusCode();
	System.out.println("Response Code is: "+ResponseCode);
	Assert.assertEquals(ResponseCode, 200);
	response.then().body("Pet.name",CoreMatchers.equalTo("doggie"));
}
@Test
public void AddPet()
{
	String xmlRequestBody="<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n"
			+ "<Pet>\r\n"
			+ "	<id>0</id>\r\n"
			+ "	<Category>\r\n"
			+ "		<id>0</id>\r\n"
			+ "		<name>string</name>\r\n"
			+ "	</Category>\r\n"
			+ "	<name>doggie</name>\r\n"
			+ "	<photoUrls>\r\n"
			+ "		<photoUrl>string</photoUrl>\r\n"
			+ "	</photoUrls>\r\n"
			+ "	<tags>\r\n"
			+ "		<Tag>\r\n"
			+ "			<id>0</id>\r\n"
			+ "			<name>string</name>\r\n"
			+ "		</Tag>\r\n"
			+ "	</tags>\r\n"
			+ "	<status>available</status>\r\n"
			+ "</Pet>";
	
	String jsonData="{\r\n"
			+ "  \"id\": 0,\r\n"
			+ "  \"category\": {\r\n"
			+ "    \"id\": 0,\r\n"
			+ "    \"name\": \"string\"\r\n"
			+ "  },\r\n"
			+ "  \"name\": \"doggie\",\r\n"
			+ "  \"photoUrls\": [\r\n"
			+ "    \"string\"\r\n"
			+ "  ],\r\n"
			+ "  \"tags\": [\r\n"
			+ "    {\r\n"
			+ "      \"id\": 0,\r\n"
			+ "      \"name\": \"string\"\r\n"
			+ "    }\r\n"
			+ "  ],\r\n"
			+ "  \"status\": \"available\"\r\n"
			+ "}";
	//Create Request Speification
		RequestSpecification requestSpec=RestAssured.given();
		//Specify URL
		requestSpec.basePath("v2/pet");
		requestSpec.baseUri("https://petstore.swagger.io");
		
		//Specify Headers
		
		//requestSpec.header("accept","application/json");
		//requestSpec.header("Content-Type","application/json");
		
		//In XML form
		
	requestSpec.header("accept","application/xml");
	requestSpec.header("Content-Type","application/xml");
	//Specify JSONData
	//requestSpec.body(jsonData);
	//Specify XML Body
	requestSpec.body(xmlRequestBody);
	//Performing POST Request
	Response response=requestSpec.post();
	System .out.println("=============XML Response============");
	response.prettyPrint();
	int ResponseCode=response.statusCode();
	System.out.println("Response Code is: "+ResponseCode);
	Assert.assertEquals(ResponseCode, 200);
	response.then().body("Pet.name",CoreMatchers.equalTo("doggie"));
	response.then().body("Pet.photoUrls[1].status",CoreMatchers.equalTo("available"));
}
}
