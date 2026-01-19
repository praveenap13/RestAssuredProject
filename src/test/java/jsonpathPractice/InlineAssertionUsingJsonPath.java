package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;

public class InlineAssertionUsingJsonPath {
    public static void main(String[] args) {
        File storefile =new File(System.getProperty("user.dir")+"/src/test/resource/store.json");
        JsonPath storejsonPath=new JsonPath(storefile);
    }
}
