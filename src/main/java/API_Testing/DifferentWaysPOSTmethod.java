package API_Testing;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;
/*
 * POST Request Body using Hashmap
 * POST Request Body using Org.JSON
 * POST Request Body using POJO class
 * POST Request Body using External JSON File Data
 * 
 */
public class DifferentWaysPOSTmethod {
	@Test
 public void PostUsingHashmap()
 {
	 HashMap data1 =new HashMap();
	 
	 HashMap data =new HashMap();
	 data1.put("name","Kishan");
	 data.put("year","2020");
	 data.put("price","45656");
	 
	 String CPUmodelSize[]= {"Intel Core i8","2TB"};
	 data.put("CPU model",CPUmodelSize);
	 
	 data1.put("data", data);
	 
	 given()
	 .contentType("application/json")
	 .body(data1)
	 
	 .when()
	 .post("https://api.restful-api.dev/objects")
	 
	 .then()
	 .statusCode(200)
	 .body("name", equalTo("Kishan") )
	 .body("year", equalTo("2020") )
	 .body("price", equalTo("45656") )
	 .body("CPU model[0]", equalTo("Intel Core i8") )
	  .body("CPU model[1]", equalTo("2TB") )
	 .header("Content-Type","application/json")
	 .log().all();
	 
 }
}
