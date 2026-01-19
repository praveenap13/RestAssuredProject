package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;
/*
 Note: Standard JSONPath expression $.books[?(@.pages > 460)] doesn't work directly
 in Rest Assured because it uses Groovy GPath syntax for filtering, not Jayway JSONPath.

 Groovy GPath syntax is already built into Rest Assured—you don't need to add any extra libraries
 or configurations to use it. Rest Assured uses GPath expressions by default when you call jsonPath()
 or use the body() method in assertions.

 */
public class CountryJsonPath {
    public static void main(String[] args) {
        File file = new File("./src/test/resource/country.json");

        JsonPath countryJsonPath = JsonPath.from(file);
        List<Object> country = countryJsonPath.getList("Countries");

        System.out.println(country);
    }
}
