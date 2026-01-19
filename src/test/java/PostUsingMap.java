import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

public class PostUsingMap {
    /*requires jackson databind dependency*/

    @Test
    public void passBodyAsMap() {

        Map<String, String> map = new HashMap<String, String>();
        map.put("employee_name", "MapTest");
        map.put("employee_salary", "99999");
        map.put("employee_age", "30");
        map.put("profile_image", "test.png");
        RestAssured.given()
                .contentType(ContentType.JSON)
                //.body(map.toString())
                .body(map)  //requires jackson databind
                .log().all()
                .when()
                .post("https://dummy.restapiexample.com/api/v1/create")
                .then()
                .assertThat().statusCode(200)
                .body("message", equalTo("Successfully! Record has been added.")).log().all();

   /*  response:for //.body(map.toString())
   {
    "status": "success",
    "data": {
        "id": 3805
    },
    "message": "Successfully! Record has been added."
}

so map of without jackson databind -not working
    */

        /*  for   .body(map)
        {
    "status": "success",
    "data": {
        "profile_image": "test.png",
        "employee_name": "MapTest",
        "employee_salary": "99999",
        "employee_age": "30",
        "id": 9409
    },
    "message": "Successfully! Record has been added."
  }
    */
    }

    @Test
    public void passBodyAsMultipleMap() {

        // First JSON Object using Hash Map
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("employee_name", "MapTest");
        data.put("profile_image", "test.png");

        // Second JSON Object using Hash Map
        Map<String, String> msg = new HashMap<String, String>();
        msg.put("updated_message", "Details of New Resource");
        msg.put("employee_age", "30");
        data.put("details", msg);
        data.put("employee_salary", "99999");
        RestAssured.given().contentType(ContentType.JSON).body(data).log().all()
                // WHEN
                .when().post("https://dummy.restapiexample.com/api/v1/create")
                // THEN
                .then().assertThat().statusCode(200)
                .body("data.employee_name", equalTo("MapTest"))
               // .log().all()
                .body("data.details.updated_message", equalTo("Details of New Resource"))
                .body("data.details.employee_age", equalTo("30")).body("data.employee_salary", equalTo("99999"))
                .body("message", equalTo("Successfully! Record has been added.")).log().all();

    }

}
