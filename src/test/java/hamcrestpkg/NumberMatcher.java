package hamcrestpkg;
import io.restassured.RestAssured;
import static org.hamcrest.Matchers.*;
public class NumberMatcher {
    public static void main(String[] args) {

        RestAssured.given()
                .when()
                .get("https://reqres.in/api/unknown")
                .then()
                .statusCode(200)
                .body("data[0].year",greaterThan(1999))
                .body("data[0].year",greaterThanOrEqualTo(1999))
                /*
                assertThat(new ArrayList<>(), empty())
assertThat(list, hasSize(3))
assertThat(list, everyItem(greaterThan(0)))
assertThat(Arrays.asList("a", "b"), hasItem("a"))
assertThat("abc", allOf(startsWith("a"), endsWith("c")))
assertThat(5, anyOf(equalTo(3), equalTo(5)))

                 */



        ;
    }
}
