import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;


public class PostRequest {
    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;

    @Test
    public void createEmployee(){

        RestAssured.baseURI="https://dummy.restapiexample.com/api/v1/create";
        requestSpecification = given().contentType(ContentType.JSON);

        String jsonString = "{\"name\":\"newapitest\",\"salary\":\"4000\",\"age\":\"29\"}";
        response= requestSpecification.body(jsonString).post();
        validatableResponse=  response.then();
        validatableResponse.assertThat().statusCode(200);
        validatableResponse.body("data.name",equalTo("newapitest"));
    }
    @Test
    public void createEmployee1(){
        String json = "{\"name\":\"apitest\",\"salary\":\"5000\",\"age\":\"30\"}";

        // GIVEN
        validatableResponse =
                 given()
                .baseUri("https://dummy.restapiexample.com/api")
                .contentType(ContentType.JSON)
                .body(json)

                // WHEN
                .when()
                .post("/v1/create")

                // THEN
                .then()
                .assertThat().statusCode(200).body("data.name", equalTo("apitest"))
                .body("message", equalTo("Successfully! Record has been added.")).log().body();

        System.out.println("Response :" + validatableResponse.extract().asPrettyString());

    }


}
