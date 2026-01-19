
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import org.json.JSONObject;
import static org.hamcrest.Matchers.equalTo;

public class PostUsingJsonObject {

    @Test
    public void passBodyAsJsonObject() {

        JSONObject data = new JSONObject();
        data.put("employee_name", "newTest");
        data.put("profile_image", "test.png");
        data.put("employee_age", "31");
        data.put("employee_salary", "11111");

    RestAssured.given()
            .baseUri("https://dummy.restapiexample.com/api/v1/create")
            .contentType(ContentType.JSON)
            .body(data.toString())
            .log()
            .all()
            .post()
            .then()
            .assertThat()
            .statusCode(200)
            .body("data.employee_name", equalTo("newTest"))
            .body("data.employee_age", equalTo("31"))
            .body("data.employee_salary", equalTo("11111"))
            .body("data.profile_image", equalTo("test.png"))
            .body("message", equalTo("Successfully! Record has been added."))
            .log().all();
    }
}
