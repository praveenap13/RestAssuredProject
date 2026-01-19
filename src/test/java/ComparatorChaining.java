import io.restassured.http.ContentType;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Employee2{
    String name;
    int age;
    double salary;

    Employee2(String name,int age,double salary){
        this.name=name;
        this.age=age;
        this.salary=salary;
    }

    @Override
   public String toString(){
       return name + " (Age: " + age + ", Salary: " + salary + ")";
   }
}
/*
This code sorts employees by age in ascending order, and if ages match, by salary in descending order, then prints the sorted list.
 */
public class ComparatorChaining {
    public static void main(String[] args) {
    List<Employee2> employees= Arrays.asList(
            new Employee2("nina",64,7245),
            new Employee2("mina",44,6245),
            new Employee2("tina",54,5245)
    );

        employees.sort(Comparator.comparing((Employee2 e)  -> e.age).thenComparing((Employee2 e) ->e.salary ,Comparator.reverseOrder()));

        System.out.println(employees);
        for (ContentType c : ContentType.values())
            System.out.println(c);
    }

}
