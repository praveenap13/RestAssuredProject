package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.Map;

public class JsonPathRestAssured2 {
    public static void main(String[] args) {
        String strJson = "[\r\n"
                + "    {\r\n"
                + "        \"id\": 1,\r\n"
                + "        \"name\": \"John Doe\",\r\n"
                + "        \"email\": \"johndoe@example.com\",\r\n"
                + "        \"age\": 30,\r\n"
                + "        \"isActive\": true,\r\n"
                + "        \"choices\": {\r\n"
                + "            \"preferredLanguage\": [\"English\", \"Spanish\", \"French\"],\r\n"
                + "            \"contactMethod\": [\"Email\", \"Phone\", \"Text\"]\r\n"
                + "        }\r\n"
                + "    },\r\n"
                + "    {\r\n"
                + "        \"id\": 2,\r\n"
                + "        \"name\": \"Jane Smith\",\r\n"
                + "        \"email\": \"janesmith@example.com\",\r\n"
                + "        \"age\": 25,\r\n"
                + "        \"isActive\": false,\r\n"
                + "        \"choices\": {\r\n"
                + "            \"preferredLanguage\": [\"English\", \"German\", \"Japanese\"],\r\n"
                + "            \"contactMethod\": [\"Email\", \"Text\"]\r\n"
                + "        }\r\n"
                + "    }\r\n"
                + "]";

        JsonPath jsonPath=new JsonPath(strJson);
        List<String> lang=  jsonPath.getList("choices.preferredLanguage");
        System.out.println(lang);

        System.out.println( jsonPath.getBoolean("[0].isActive"));
        List<Map<String, Object>> allElements = jsonPath.getList("");

        /*Iterate the list to fetch Id and IsActive*/
        for (Map<String, Object> element : allElements)
        {
            boolean isActive = (boolean) element.get("isActive");
            if(isActive) //If IsActive is True then print Id
                System.out.println("Id : " + element.get("id"));
        };




    }
}
