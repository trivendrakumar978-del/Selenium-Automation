package API_Testing;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;


public class HTTPRequest {
	private static final String CreateUser = null;
	String id;
	
@Test(enabled=false)
    public void getUsers() {

        given()

        .when()
            .get("https://reqres.in/api/users?page=2")

        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .log().all();
    }
@Test(priority=2)
public void CreateUser()
{
    HashMap data = new HashMap();
    data.put("name", "Ajay");
    data.put("job", "AI");
    data.put("serialNo", "1223");

    id= given()
    .log().uri()
    .contentType("application/json")
    .body(data)
.when()
    .post("https://api.restful-api.dev/objects")
    .jsonPath().getString("id");
//.then()
   // .log().all()
  //  .statusCode(200);
}

@Test(priority=3,dependsOnMethods= {"CreateUser"})
public void UpdateUser()
{
	HashMap data = new HashMap();
    data.put("name", "Ajay");
    data.put("job", "QA");
    data.put("serialNo", "1999");
    data.put("Data", "50");
     given()
    .log().uri()
    .contentType("application/json")
    .body(data)
.when()
    .put("https://api.restful-api.dev/objects/"+id)
   
.then()
    .log().all()
    .statusCode(200);


}

@Test(priority=4,dependsOnMethods= {"UpdateUser"})
public void DeteleUser()
{
	given()
	
	.when()
	.delete("https://api.restful-api.dev/objects/"+id)
	
	.then()
	.statusCode(200)
	.log().all();
}

}
