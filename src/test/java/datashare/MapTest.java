package datashare;

import java.util.LinkedHashMap;

public class MapTest {
    //

    public static void main(String[] args) {
        final LinkedHashMap<String,Object> dataMap=new LinkedHashMap<>();
        dataMap.put("A",5);
        dataMap.put("B",6);
        dataMap.put("c",6);
        dataMap.put("B",6);
    }
}
