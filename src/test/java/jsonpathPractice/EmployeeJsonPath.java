package jsonpathPractice;
import io.restassured.path.json.JsonPath;
import pojos.Employee;

import java.io.File;
import java.util.List;
import java.util.Map;

public class EmployeeJsonPath {

    public static void main(String[] args) {
        File employeejsonFile = new File(System.getProperty("user.dir")+"/src/test/resource/employee.json");

        JsonPath employeejsaonpath = new JsonPath(employeejsonFile);

        System.out.println(employeejsaonpath.getString("[0].firstname"));

        List<String> empFirstname= employeejsaonpath.getList("findAll{it.gender=='female'}.firstname");
        System.out.println(empFirstname);

        List<String> emplastname  =employeejsaonpath.getList("lastname");
        System.out.println(emplastname);
        List<String> emplastname2  = employeejsaonpath.getList("findAll{it.lastname}");
        System.out.println(emplastname2);
        String emplastname3  =employeejsaonpath.getString("findAll{it.lastname}");
        System.out.println(emplastname3);

        String emp  = employeejsaonpath.getString("find{it.lastname=='Singh' & it.firstname =='Anshit'}");
        System.out.println(emp);
        String empid  =employeejsaonpath.getString("find{it.lastname=='Singh' & it.firstname=='Anshit'}.id");
        System.out.println(empid);

        Map<String,String> employee=employeejsaonpath.getJsonObject("[0]");
        System.out.println(employee);

        // PASS JSONoBJECT IN JASONPATH

        File fileJsonObject;
        fileJsonObject = new File("./src/test/resource/employeeset.json");
        System.out.println( fileJsonObject.exists());
      //  from(file| url|Reader|inputStream)
      JsonPath jsonPathEmployeeSet = JsonPath.from(fileJsonObject);
        // To get one value using index
       String email1 = jsonPathEmployeeSet.get("[1].email");
        System.out.println(email1);
        System.out.println("Email employee :"+ jsonPathEmployeeSet.getString("[0].email"));
        Map<String,String> secondEmployee =  jsonPathEmployeeSet.getJsonObject("[1]");
        System.out.println(secondEmployee);

        // To get one value from different JSON objects in the array
       List<String> listOffirstname= jsonPathEmployeeSet.getList("findAll{it.id}.firstname");
       System.out.println(listOffirstname);
        List<String> listOffirstname2= jsonPathEmployeeSet.getList("firstname");
        System.out.println(listOffirstname2);
        System.out.println("Total number of employees : " + jsonPathEmployeeSet.getString("size()"));


//deserialization
      Employee e1=  jsonPathEmployeeSet.getObject("[1]", Employee.class);// "$" jackson is required
        System.out.println(e1.getEmail());
        System.out.println(e1.getId());
        System.out.println(e1.getFirstname());
        System.out.println(e1.getLastname());


        String jsonObject = "{\r\n" +
                "  \"id\": 1,\r\n" +
                "  \"firstname\": \"Anchita\",\r\n" +
                "  \"lastname\": \"Sharma\",\r\n" +
                "  \"email\": \"anchita.sharma@codingninjas.com\",\r\n" +
                "  \"gender\": \"Female\"\r\n" +
                "}";
        JsonPath jsonPath=new JsonPath(jsonObject);
        Employee employeedetail= jsonPath.getObject("$",Employee.class);
        System.out.println(employeedetail.getEmail());
        System.out.println(employeedetail.getId());
        System.out.println(employeedetail.getFirstname());
        System.out.println(employeedetail.getLastname());







    }
}
