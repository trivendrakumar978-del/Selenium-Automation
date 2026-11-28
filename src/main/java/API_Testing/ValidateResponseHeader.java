package API_Testing;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader {

    @Test
    public void GetSingleUser() {
        // Specify Base URI
        RequestSpecification requestSpec = RestAssured.given();
        requestSpec.baseUri("https://reqres.in");
        requestSpec.basePath("/api/users/2");

        // Create GET Request
        Response response = requestSpec.get();

        // Validate "Content-Type" Header
        String contentType = response.getHeader("Content-Type");
        System.out.println("Content Type: " + contentType);

        // Assertion (TestNG: actual, expected, message)
        Assert.assertEquals(contentType, "application/json; charset=utf-8",
                "Header Content-Type is mismatch.");

        // Read and print all headers
        Headers headerList = response.getHeaders();
        System.out.println("\n=== Response Headers ===");
        for (Header header : headerList) {
            System.out.println("Key: " + header.getName() + " | Value: " + header.getValue());
        }
    }
}
