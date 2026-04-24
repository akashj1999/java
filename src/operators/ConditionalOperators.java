package operators;

public class ConditionalOperators {

    /*  && , Logical And: returns true when all condition are true.
        || , Logical OR : returns true if at least one condition is true.
        !  , Logical Not : returns true when a condition is false and vice versa.
     */

    public static void main(String[] args) {

        int a = 10;
        int b = 30;
        int c = 40;
        int d = 20;

            boolean t1 = (a < b && b < c  && d > c );
               System.out.println("value of t1 is "+t1);

        int k = 20; //if else condition
        int l = 30;

        if ( a < b ){
            System.out.println("k is smaller");
        }else {
            System.out.println(" l is larger");
        }
    }
}