package jsonpathPractice;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

public class JsonPathRestAssured3 {
    public static void main(String[] args) {

//          String s1=  "{\n  \"page\": 1," +
//                  "\n  \"per_page\": 6," +
//                  "\n  \"total\": 12," +
//                  "\n  \"total_pages\": 2," +
//                  "\n  \"data\": [\n    " +
//                  "{\n      \"id\": 1," +
//                  "\n      \"email\": \"george.bluth@reqres.in\",\n" +
//                  "      \"first_name\": \"George\"," +
//                  "\n      \"last_name\": \"Bluth\",\n     " +
//                  " \"avatar\": \"https://reqres.in/img/faces/1-image.jpg\"\n    },\n   " +
//                  " {\n      \"id\": 2,\n      \"email\": \"janet.weaver@reqres.in\",\n   " +
//                  "   \"first_name\": \"Janet\",\n      \"last_name\": \"Weaver\",\n    " +
//                  "  \"avatar\": \"https://reqres.in/img/faces/2-image.jpg\"\n    },\n   " +
//                  " {\n    " +
//                  "  \"id\": 3,\n      \"email\": \"emma.wong@reqres.in\",\n   " +
//                  "" +
//
//                  "   \"first_name\": \"Emma\",\n      \"last_name\": \"Wong\",\n  " +
//                  "    \"avatar\": \"https://reqres.in/img/faces/3-image.jpg\"\n    },\n  " +
//                  "  {\n      \"id\": 4,\n      \"email\": \"eve.holt@reqres.in\",\n    " +
//                  "  \"first_name\": \"Eve\",\n      \"last_name\": \"Holt\",\n    " +
//                  "  \"avatar\": \"https://reqres.in/img/faces/4-image.jpg\"\n    },\n " +
//                  "   {\n      \"id\": 5,\n      \"email\": \"charles.morris@reqres.in\",\n    " +
//                  "  \"first_name\": \"Charles\",\n      \"last_name\": \"Morris\",\n   " +
//                  "   \"avatar\": \"https://reqres.in/img/faces/5-image.jpg\"\n    },\n  " +
//                  "  {\n      \"id\": 6,\n      \"email\": \"tracey.ramos@reqres.in\",\n  " +
//                  "    \"first_name\": \"Tracey\",\n      \"last_name\": \"Ramos\",\n   " +
//                  "   \"avatar\": \"https://reqres.in/img/faces/6-image.jpg\"\n    }\n  ]," +
//                  "\n  \"support\": {\n    \"url\": \"https://reqres.in/#support-heading\"," +
//                  "\n    \"text\": \"To keep ReqRes free, contributions towards server costs are appreciated!\"\n  }\n}";


        String endpoint = "https://reqres.in/api/users?page=1";

        // Step 2: Call the API
        RequestSpecification reqSpec =  RestAssured.given();
        Response response = reqSpec.get(endpoint);

        // Step 3: Extract the JSON response as a JsonPath object
        JsonPath jsonPath = response.jsonPath();

        // Step 4: Get a list of all first names from the 'data' array
        //JsonPath class provides getList method to get list of values inside an array
        List<String> lstFirstName = jsonPath.getList("data.first_name");

        // Step 5: Validate if first name is present in list of first_name extracted in Step 4.
        boolean TraceyPresentInFirstName = lstFirstName.contains("Tracey");
        if (TraceyPresentInFirstName)
            System.out.println("Pass");
        else
            System.out.println("Fail");

    }

       }

