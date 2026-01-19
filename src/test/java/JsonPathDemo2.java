//import com.jayway.jsonpath.JsonPath;
import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.Map;

public class JsonPathDemo2 {
    public static void main(String args[]) {

        String jsonString = "{\n" +
                "                \"store\":\n" +
                "        {\n" +
                "            \"book\": [\n" +
                "            {\n" +
                "                \"category\":\"reference\",\n" +
                "                    \"author\":\"Nigel Rees\",\n" +
                "                    \"title\":\"Sayings of the Century\",\n" +
                "                    \"price\":8.95\n" +
                "            },\n" +
                "            {\n" +
                "                \"category\":\"fiction\",\n" +
                "                    \"author\":\"Evelyn Waugh\",\n" +
                "                    \"title\":\"Sword of Honour\",\n" +
                "                    \"price\":12.99\n" +
                "            },\n" +
                "            {\n" +
                "                \"category\":\"fiction\",\n" +
                "                    \"author\":\"Herman Melville\",\n" +
                "                    \"title\":\"Moby Dick\",\n" +
                "                    \"isbn\":\"0-553-21311-3\",\n" +
                "                    \"price\":8.99\n" +
                "            },\n" +
                "            {\n" +
                "                \"category\":\"fiction\",\n" +
                "                    \"author\":\"J. R. R. Tolkien\",\n" +
                "                    \"title\":\"The Lord of the Rings\",\n" +
                "                    \"isbn\":\"0-395-19395-8\",\n" +
                "                    \"price\":22.99\n" +
                "            }\n" +
                "        ],\n" +
                "            \"bicycle\":{\n" +
                "                \"color\":\"red\",\n" +
                "                    \"price\":19.95\n" +
                "            }\n" +
                "        },\n" +
                "        \"expensive\":10\n" +
                "    }";

        JsonPath jsonPath=new JsonPath(jsonString);
       Map<String,String> allElements= jsonPath.getMap("");
        for ( Map.Entry<String,String> element : allElements.entrySet())
        {
           System.out.println(element);
        }



//        String allBooks = JsonPath.read(jsonString, "$..*").toString();
//        System.out.println("--------------- All books in the store --------------");
//        System.out.println(allBooks);


//get all books where author attribute equals to 'sam'
//        String author = JsonPath.read(jsonString, "$.store.book[?(@title=='Sword of Honour')].author").toString();
//        System.out.println("---------------Specific author--------------");
//       System.out.println(author);

        // All bicycles in the store
//        String allBicycles = JsonPath.read(jsonString, "$..bicycle").toString();
//        System.out.println("--------------- All bicycles in the store ---------------");
//        System.out.println(allBicycles);
//
//        // The number of books
//        String noOfBooks = JsonPath.read(jsonString, "$..book.length()").toString();
//        System.out.println("--------------- The number of books ---------------");
//        System.out.println(noOfBooks);
//
//       // The authors of all books
//        String authors = JsonPath.read(jsonString, "$.store.book[*].author").toString();
//        System.out.println("--------------- Author of all Books ---------------");
//        System.out.println(authors);
//
//         // All authors
//        String allAuthors = JsonPath.read(jsonString, "$..author").toString();
//        System.out.println("--------------- All Authors ---------------");
//        System.out.println(allAuthors);
//
//// All details of the store
//        String store = JsonPath.read(jsonString, "$.store.*").toString();
//        System.out.println("--------------- All details of the store ---------------");
//        System.out.println(store);
//
//// Price of store
//        String storePrice = JsonPath.read(jsonString, "$.store..price").toString();
//        System.out.println("--------------- price of store ---------------");
//        System.out.println(storePrice);
//    }


    }
}

