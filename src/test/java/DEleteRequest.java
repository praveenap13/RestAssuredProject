
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DEleteRequest {

    ValidatableResponse validatableResponse;
    RequestSpecification requestSpecification;
    Response response;

    @Test
    public void deleteUser() {

        RestAssured.baseURI = "https://dummy.restapiexample.com/api";
        // Create a request specification
        requestSpecification = given();
        // Calling DELETE method
        response = requestSpecification.delete("/v1/delete/3");
        // Let's print response body.
        String resString = response.prettyPrint();
        /*
         * To perform validation on response,
         * we need to get Validatable Response type of response
         */
        validatableResponse = response.then();
        // Get status code
        validatableResponse.statusCode(200);
        // It will check if status line is as expected
        validatableResponse.statusLine("HTTP/1.1 200 OK");
        // Check response - message attribute
        validatableResponse.body("message", equalTo("Successfully! Record has been deleted"));

    }
    @Test
    public void deleteUser1() {

        validatableResponse = given()
                .baseUri("https://dummy.restapiexample.com/api")
                .contentType(ContentType.JSON)
                .when()
                .delete("/v1/delete/3")
                .then()
                .assertThat().statusCode(200)
                .body("message", equalTo("Successfully! Record has been deleted"));

        System.out.println("Response :" + validatableResponse.extract().asPrettyString());

    }
}
