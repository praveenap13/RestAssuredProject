package datashare;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class ShareDataAmongMethodsWithCommonClass {

private int bookingId;

    @Test(priority=1)
    public void createBooking(){

      DataStore.BOOKING_ID = RestAssured.given().contentType(ContentType.JSON)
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
                .extract()
                .jsonPath()
                .getInt("bookingid");

     // DataStore.BOOKING_ID=bookingId;
    }

    @Test(priority=2)
    public void getCreatedBooking(){
        String response=  RestAssured.given()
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
