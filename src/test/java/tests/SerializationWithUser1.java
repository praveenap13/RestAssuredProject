package tests;

import classes.User1;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializationWithUser1 {

    public static void main(String[] args) throws JsonProcessingException {

        //serialization
        User1 user1 = new User1();
        //user.setName("Alice");
        //user.setAge(25);

        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(user1);
        System.out.println(json);

        //deserialization
        User1 userd = mapper.readValue(json, User1.class);

        System.out.println(userd.getName());
        System.out.println(userd.getAge());

        //deserialization
        String json1 = "{\"name\":\"Alice\",\"age\":25}";
        User1 user = mapper.readValue(json1, User1.class);

        System.out.println(user.getName()); // Alice
        System.out.println(user.getAge());  // 25

    }
}
