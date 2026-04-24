package operators;

public class RelationalOperators {
    /*   == , equal to
         != , not equal to
         <  , less than
         <= ,  less than equal to
         > ,  greater than.
         >= , greater than equal to
     */

    public static void main  (String[] args){

           int a = 10;
           int b = 30;

             boolean t1 = ( a == b);
             System.out.println(t1); //false

              boolean t2 = ( a != b);
              System.out.println(t2); //true

              boolean t3 = (a < b);
              System.out.println(t3);//true

           int c = 19 ;
           int  d = 20;

              boolean t4 = (c <= d);//true
                   System.out.println(t4);

           int e = 40;
           int f = 60;

             boolean t5 = ( e >= f );
               System.out.println(t5);//false

             boolean t6 = ( e > f);
                System.out.println(t6);//false
    }
}
