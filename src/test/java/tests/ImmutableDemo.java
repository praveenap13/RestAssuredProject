package tests;

import pojos.Immutable;

public class ImmutableDemo {

    public static void main(String[] args) {

        Immutable immutable=new Immutable("Veena",32);
        System.out.println(immutable.getName());
        Immutable immutable1=new Immutable("Ram",43);
        System.out.println(immutable.getName());

    }
}
