package datashare;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

public class ShareDataAmongMethodsWithCommonMapDictionary {

private int bookingId;

    @Test(priority=1)
    public void createBooking(){

      bookingId = RestAssured.given().contentType(ContentType.JSON)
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
        DataStoreAsMap.setValue("BookingId",bookingId);
    }

    @Test(priority=2)
    public void getCreatedBooking(){
       int bookingId= (int)DataStoreAsMap.getValue("BookingId");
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
