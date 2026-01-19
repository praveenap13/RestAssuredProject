package jsonpathPractice;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;

public class GlossaryJsonPath {

    public static void main(String[] args) {
        File file = new File(System.getProperty("user.dir") + "/src/test/resource/glossary.json");

        JsonPath glossaryJsonPath = new JsonPath(file);
       List< String> glassSeeAlso = glossaryJsonPath.getList("glossary.GlossDiv.GlossList.GlossEntry.GlossDef.GlossSeeAlso");
        System.out.println(glassSeeAlso);
        List<String> glassSeeAlso2 = glossaryJsonPath.getList("$.glossary..GlossSeeAlso");

        System.out.println(glassSeeAlso2);

      int size=  glossaryJsonPath.getInt("size()");

        System.out.println(size);

        String size1=  glossaryJsonPath.getString("size()");

        System.out.println(size1);

    }
}
