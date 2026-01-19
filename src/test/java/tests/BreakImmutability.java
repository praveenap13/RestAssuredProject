package tests;

import classes.Employee;
import classes.Employee2;
import java.util.Date;

public class BreakImmutability {

    public static void main(String[] args) {

        Date date=new Date();
        Employee emp = new Employee("Alice", date);
        date= emp.getJoiningDate();
        System.out.println( date.toString());

        date.setTime(0);//Thu Jan 01 05:30:00 IST 1970
        System.out.println( date.toString());

        Employee emp1 = new Employee("Bob", new Date());
        Date d = emp1.getJoiningDate();
        System.out.println( d.toString());

        //immutable class with defensive copy
        System.out.println("with defensive copy");
                Date date2=new Date();//system.currenttimemilis
        Employee2 emp2 = new Employee2("Alice", date2);
        date2= emp2.getJoiningDate();
        System.out.println( date2.toString());

    }

}
