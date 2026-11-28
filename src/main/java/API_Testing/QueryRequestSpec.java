package API_Testing;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class QueryRequestSpec {
	@Test
	public void createUser() {

	    // Create JSON data
	    JSONObject json = new JSONObject();
	    json.put("Name", "Rekha");
	    json.put("Job", "QA");
	    json.put("Post", "Manager");

	    // Create RequestSpecification(Interface)
	    RequestSpecification requestSpec = RestAssured.given();

	    // Set URL
	    requestSpec.baseUri("https://reqres.in");
	    requestSpec.basePath("/api/users");

	    // Add headers and body
	    requestSpec.contentType(ContentType.JSON);
	    requestSpec.body(json.toJSONString()).header("header1","header1Value");

	    //Query Details From Request Specification
	    QueryableRequestSpecification queryRequest=SpecificationQuerier.query(requestSpec);
	    System.out.println("Base URI: "+queryRequest.getBaseUri());
	    System.out.println("Base Path: "+queryRequest.getBasePath());
	    System.out.println("Header: "+queryRequest.getContentType());
	    System.out.println("Body: "+queryRequest.getBody().toString());
	    Headers headerList = queryRequest.getHeaders();
        System.out.println("\n=== Response Headers ===");
        for (Header header : headerList) {
            System.out.println("Key: " + header.getName() + " | Value: " + header.getValue());
	    }
	    
	    
	    
	}

}


