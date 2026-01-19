package datashare;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

public class ShareData {

    @Test
    public void createBooking(){

     int bookingId =
             //ValidatableResponse res=
                        RestAssured.given().contentType(ContentType.JSON)
                            .baseUri("https://restful-booker.herokuapp.com/booking")
                      .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .post()
                .then()
                .log()
                .all()
                .statusCode(200)
                .extract().body()
                .jsonPath()
                .getInt("bookingid");

   String response = RestAssured.given()
             .contentType(ContentType.JSON)
             .baseUri("https://restful-booker.herokuapp.com/booking/"+bookingId)
             .get()
             .then()
             .extract()
             .response().asString();

   System.out.println("Print response");
        System.out.println(response);
    }
}
