package tests;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import pojos.User;

public class UserSerialization {
/*When no getter No serializer found for class pojos.User and no properties discovered to create
BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)*/

    public static void main(String[] args) throws JsonProcessingException {

        User user=new User();
        ObjectMapper objectMapper=new ObjectMapper();
        String jsonString=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
        System.out.println(jsonString);

        String names="{\"name\" : \"Seeta\"}";
        User user2=  objectMapper.readValue(names,User.class);
        System.out.println( user2.getName());

    }
}
