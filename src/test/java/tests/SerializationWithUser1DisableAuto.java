package tests;

import classes.User1;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationWithUser1DisableAuto {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        mapper.disable(MapperFeature.AUTO_DETECT_FIELDS); // stops autodetecting fields
        mapper.disable(MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS); // stops setting fields
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.NONE); // stops field-access fully
        mapper.disable(MapperFeature.AUTO_DETECT_CREATORS);
        mapper.disable(com.fasterxml.jackson.databind.MapperFeature.AUTO_DETECT_FIELDS);
        User1 user = mapper.readValue("{\"name\":\"Alice\",\"age\":25}", User1.class);
   user.getName();
    }
}
