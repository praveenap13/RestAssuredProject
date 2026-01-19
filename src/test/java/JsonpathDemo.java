//import com.jayway.jsonpath.JsonPath;
import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.Map;

public class JsonpathDemo {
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


      JsonPath jsonPath= JsonPath.from(jsonString);
      //"$..*").toString();
       List<Map<String,String>> li= jsonPath.getList("store.book");
        System.out.println("--------------- All books in the store --------------");
        System.out.println(li);
    }
}
