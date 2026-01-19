import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetAPIRequest {
    RequestSpecification requestSpecification;
    Response response;
    ValidatableResponse validatableResponse;
    @Test
    public void getEmployeeData1() {
        RestAssured.baseURI = "http://dummy.restapiexample.com/api/v1/employees";
        requestSpecification = RestAssured.given().contentType("Application/JSON");
        response = requestSpecification.get();
        String resString = response.prettyPrint();
        System.out.println("Response Details : " + resString);
    }
    @Test
    public void getEmployeeData(){
      Response response=  RestAssured.given()
                .baseUri("http://dummy.restapiexample.com/api/v1/employees")
                .log()
                .all()
                .when()
                .get()
                .then()
                .log()
                .all()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200);

    }


}
