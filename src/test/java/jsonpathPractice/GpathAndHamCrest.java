package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GpathAndHamCrest {
    public static void main(String[] args) {
        File file = new File("./src/test/resource/products.json");
       JsonPath productsJsonPath= JsonPath.from(file);


        given()
                .when()
                .get("https://reqres.in/api/users?page=2") // Replace with actual endpoint
                .then()
                .statusCode(200)
                .body("data.findAll{it.first_name=='Michael'}.email",hasItems("michael.lawson@reqres.in"))
        .body("page",equalTo(2))
                .body("page",is(not(equalTo(3))))
                .body("data[0].first_name",equalTo("Michael"))
                .body("data[0].last_name", equalTo("Lawson"))
                .body("data[0].email", equalTo("michael.lawson@reqres.in"))
                .body("data.collect{it.email}",hasItems(
                        "michael.lawson@reqres.in",
                        "lindsay.ferguson@reqres.in",
                        "tobias.funke@reqres.in",
                        "byron.fields@reqres.in",
                        "george.edwards@reqres.in",
                        "rachel.howell@reqres.in"
                        )
                     )



        ;






    }
}
