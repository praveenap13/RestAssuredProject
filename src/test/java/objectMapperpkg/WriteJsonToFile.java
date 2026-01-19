package objectMapperpkg;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class WriteJsonToFile {
    /*
    ObjectMapper.writeValue() method writes the Java object obj to the file output.json.

Jackson automatically serializes the MyObject class into JSON.
     */
    public static void main(String[] args) throws IOException {

        MyObject obj = new MyObject("Hania",30);
        ObjectMapper mapper=new ObjectMapper();
        mapper.writeValue(new File("./src/test/resource/text.json"),obj);
        System.out.println("JSON written to file successfully!");

    }
}
