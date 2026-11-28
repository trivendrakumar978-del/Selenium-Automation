package API_Testing;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Test_PUTmethod {
	@Test
public void test04()
{
	JSONObject jsonData=new JSONObject();
	jsonData.put("name","Ajay");
	jsonData.put("job","AI");
	jsonData.put("data","1223");
	
	//BDD Formate
	RestAssured.baseURI="https://api.restful-api.dev/objects/ff8081819782e69e019a67a756c110fa";
	RestAssured.
	given().header("Content-Type","application/json").contentType(ContentType.JSON).body(jsonData.toJSONString()).
	log().all().
	when().put().
	then().statusCode(200).log().all();
			 
}
}
