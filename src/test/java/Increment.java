public class Increment {

    public static void main(String[] args) {

        int c = 10;

        System.out.println(c++); // Line 1   //10
        System.out.println(++c); // Line 2   //12
        System.out.println(c--); // Line 3   //12
        System.out.println(--c);// Line 4    //10

        int a = 10;
        /*
            a>0 first check condition
           a-- then decrement
           print
         */
        while (a-- > 0) {
            System.out.print(a + " ");
        }
        System.out.println();

        int b = 10;
        /*
           --b
           b>0
           print
         */
        while (--b > 0) {
            System.out.print(b + " ");
        }

        System.out.println("increment");
        int d = 1;
        /*
           a>0
           a--
           print
         */
        while (d++ <10) {
            System.out.print(d + " ");
        }
        System.out.println();

        int e = 1;
        /*
           --b
           b>0
           print
         */
        while (++e <10 ) {
            System.out.print(e + " ");
        }
    }
}