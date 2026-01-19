package hamcrestpkg;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;

public class EqualityIdentityMatchers {
    public static void main(String[] args) {

        RestAssured.given()
                .when()
                .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
//                .body("total",equalTo(12))
//        .body("total",is(12))
//                .body("total",is(equalTo(12)))
//                .body("total",not(equalTo(11)))
//                .body("data[0]",hasKey("email"))
//                .body("data[0]",hasValue("michael.lawson@reqres.in"))
//                .body("data[0]",hasEntry("last_name","Lawson"))
                .body("support.url",notNullValue())//nullValue()
                .body("data[0].avatar",instanceOf(String.class))
                .body("data[0].email",containsString("@reqres.in"))
                .body("data[0].avatar",startsWith("https"))
                .body("data[0].avatar",endsWith("image.jpg"))
                .body("data[0].first_name",equalToIgnoringCase("micHael"))
                ;
    }
}
