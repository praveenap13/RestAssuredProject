package jsonpathPractice;


import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.Map;

public class JsonPathRestAssured {
    public static void main(String[] args) {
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


//Extracting bicycle price (Decimal value)

        JsonPath jsonPath=new JsonPath(jsonString);
        double price=  jsonPath.getDouble("store.bicycle.price");
        System.out.println(price);
      // Extracting bicycle colour (String value)

        String color= jsonPath.getString("store.bicycle.color");
        System.out.println(color);

       // Extracting category of first book from a array of book
        String category=  jsonPath.getString("store.book[1].category");
        System.out.println(category);

       //. Extracting author of last book
        String lastauthor=jsonPath.getString("store.book[-1].author");
        System.out.println(lastauthor);

        //get category of last book using index 3
        String strLastBookCategoryUsing3 = jsonPath.getString("store.book[3].author");
        System.out.println(strLastBookCategoryUsing3);

         // List of categories of all books using getList()
         List<String> catogaryList= jsonPath.getList("store.book.category");
         System.out.println(catogaryList);

        Map<String,Object> book1= jsonPath.getMap("store.book[0]");
        System.out.println(book1);


        // Get the author of the book titled "Sayings of the Century"
        String author = jsonPath.getString("$.store.book[?(@.title == 'Sayings of the Century')].author");
        System.out.println(author);

    }
}
