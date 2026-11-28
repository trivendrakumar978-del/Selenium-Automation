package ApiTesting;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Firstrequest {

    @Test
    void testcase01() {

        // Send GET request
        Response res = RestAssured.get("http://httpbin.org/");

        // Print full response as string
        System.out.println("Response Body:");
        System.out.println(res.asString());

        // Print Status Code
        System.out.println("Status Code: " + res.getStatusCode());
    }
}
