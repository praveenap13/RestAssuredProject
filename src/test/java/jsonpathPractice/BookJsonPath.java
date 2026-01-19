package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.IOException;

import java.io.File;
import java.util.List;
import java.util.Map;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BookJsonPath {

    public static void main(String[] args) throws IOException {

        File bookFile = new File("./src/test/resource/book.json");
        JsonPath bookJsonPath = new JsonPath(bookFile);

        //OR

        //JsonPath  bookJsonPath = JsonPath.from(bookFile);
       // Filter books with pages > 460

        List<Object> bookList = bookJsonPath.getList("books.findAll{it.pages>460}");
        System.out.println(bookList);

        List<Map<String, Object>> bookList2 = bookJsonPath.getList("books.findAll{it.pages>460}");
        System.out.println(bookList2);

        for(Map<String,Object> bookMap:bookList2){
          System.out.println( bookMap.get("title") +" "+"pages: "+ bookMap.get("pages"));
        }

        Response response = RestAssured
                .given()
                .when()
                .get("https://api.restful-api.dev/objects");
        // Replace with actual endpoint
     // System.out.println(response.getBody().asString());
        System.out.println("all books price>460");
        List<Map<String, Object>> filteredBooks = response
                .jsonPath()
                .getList("findAll{it.data.price > 460}");
        System.out.println(filteredBooks);

//        filteredBooks.forEach(book -> {
//            System.out.println(book.get("name") + ": " );
//        });


    }
}
