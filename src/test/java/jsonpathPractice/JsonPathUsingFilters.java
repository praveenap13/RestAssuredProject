package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;

public class JsonPathUsingFilters {

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));// C:\Users\praparab5\IdeaProjects\RestAssuredProject
        File file =new File(System.getProperty("user.dir")+"/src/test/resource/squad.json");

        JsonPath sqadjsonPath=new JsonPath(file);

        System.out.println(sqadjsonPath.getList("members.name"));
        System.out.println(sqadjsonPath.getString("members[0].name"));

        File personfile =new File(System.getProperty("user.dir")+"/src/test/resource/person.json");
        JsonPath personjsonPath=new JsonPath(personfile);
        System.out.println(  personjsonPath.getInt("find{it.firstName=='John' & it.lastName=='Doe'}.age"));

        File item1file =new File(System.getProperty("user.dir")+"/src/test/resource/item1.json");

        JsonPath jsonPathForItem1=new JsonPath(item1file);
       // System.out.println(  jsonPathForItem1.getList("items.item[*].batters.batter[*].findAll{it.type == 'Regular'}.id"));

        File colorfile =new File(System.getProperty("user.dir")+"/src/test/resource/color.json");

        JsonPath jsonPathForcolor=new JsonPath(colorfile);
       System.out.println(  jsonPathForcolor.getString("findAll{it.color == 'blue'}.value"));


    }
}
