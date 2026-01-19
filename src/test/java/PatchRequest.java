import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.ValidatableResponse;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.equalTo;


public class PatchRequest {

    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;

    @Test
    public void updateUser() {

        String jsonString = "{\"name\": \"William\"}";
        RestAssured.baseURI = "https://reqres.in/api/users/2";
        RequestSpecification requestSpecification  = RestAssured.given();
                 requestSpecification.contentType(ContentType.JSON);
                 requestSpecification.body(jsonString);
                 response=  requestSpecification.patch();
                 String upadtedresponse=  response.prettyPrint();
           validatableResponse  = response.then();
           validatableResponse.statusCode(200);
           validatableResponse.statusLine("HTTP/1.1 200 OK");
           validatableResponse.body("name",equalTo("William"));

    }

    @Test
    public void updateUser1() {
    String jsonString = "{\"name\": \"Willia\"}";

    validatableResponse=  RestAssured.given()
                .baseUri("https://reqres.in/api/users/2")
                .contentType(ContentType.JSON)
                .body(jsonString)
                .log()
                .all()
                .when()
                .patch()
                .then()
                .log()
                .all()
                .statusCode(200)
                .statusLine("HTTP/1.1 200 OK")
                .body("name",equalTo("Willia"));
    }
}














