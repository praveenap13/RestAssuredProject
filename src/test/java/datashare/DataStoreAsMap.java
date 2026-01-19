package datashare;

import java.util.LinkedHashMap;

public class DataStoreAsMap {
    private DataStoreAsMap(){}
/*
private controls visibility from outside.
final freezes the reference, not the object.
final controls immutability of the reference inside the class itself.
 */
    private static final LinkedHashMap<String,Object> dataMap=new LinkedHashMap<>();

    public static void setValue(String key,Object value){
        dataMap.put(key,value);
    }

    public static Object getValue(String key){
      return dataMap.get(key);
    }
}
