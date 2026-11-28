package API_Testing;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class test_POSTmethod {

    @Test
    public void test03() {
        // GIVEN
        JSONObject jsonData = new JSONObject();
        jsonData.put("name", "Trivendra");
        jsonData.put("job", "QA");
        jsonData.put("data", "1222");

     // BDD Format
        RestAssured.baseURI = "https://api.restful-api.dev/objects";

        RestAssured
            .given()
                .header("Content-Type", "application/json")
                .contentType(ContentType.JSON)
                .body(jsonData.toJSONString())   // ✅ correct for org.json.simple
                .log().all()
            .when()
                .post()
            .then()
                .log().all()
                .statusCode(200);
    }
}
