import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class ExtractResponse {

    @Test
    public void passBodyAsJsonObject() {

        JSONObject data = new JSONObject();
        data.put("employee_name", "Testnew1");
        data.put("profile_image", "test.png");
        data.put("employee_age", "32");
        data.put("employee_salary", "11111");

        Response response = RestAssured.given()
                .baseUri("https://dummy.restapiexample.com/api/v1/employees")
                .contentType(ContentType.JSON)
                // .body(data.toString())
                .log()
                .all()
                .get()
                .then()
                .assertThat()
                .statusCode(200)
                .extract().response();
        System.out.println(response.asString());
        System.out.println(response.prettyPrint());
        System.out.println(response.getBody().asPrettyString());
        System.out.println(response.getBody().asString());
//        JsonPath jsonPath=response.jsonPath();
//       String name= jsonPath.get("employee_name");
    }
}
