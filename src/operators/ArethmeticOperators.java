package operators;

public class ArethmeticOperators {

    public static void main (String [] args){
          //Addition
         int a = 10;
         int b = 20;

           System.out.println("Sum = " +( a + b ));

    }
}

class Subtraction{

    public static void main (String [] args){

         int c = 30;
         int d = 10;

         System.out.println("sub value is = "+ (c - d));
    }

}

class Multiplication {

     public static void main (String[]args){

         int e = 74;
         int f = 83;

          System.out.println("your multiply value is = "+ (e * f));

     }
}

class Division{

     public static void main(String [] args){

         int g = 20;
         int h = 4;

          System.out.println("division is a = "+ (g / h));
     }
}

class module{

    public static void main (String [] args){

        int i = 20;
        int j = 3;

          System.out.println("remainder = "+ (i % j));
    }
}

class increment {

    public static void main(String [] args) {

        int a = 5;
        a++;

             System.out.println(" after increment "+a); // post increment


        int b = 10;

             System.out.println(b++);// post increment
              System.out.println(b);// after increment value

        int c = 10;

             System.out.println((++c) + (++c)); //pre increment = 23
    }
}

class decrement{

     public static void main (String [] args){

         int a = 5;
         a--;

                System.out.println("decrement value is = "+a);//post decrement

          int b = 12;

               System.out.println(b--);
                 System.out.println(b);


          int c = 13;

            System.out.println((c--) - (c--));//post decrement//1

         int d = 14;

             System.out.println((--d) - (--d));//pre  decrement

         int g = 13;

         System.out.println((--g) - (++g)); //mix pre-pro incre-decre
         System.out.println((++g) - (--g));
         System.out.println((g++) - (--g)) ;
         System.out.println((g--) -(++g));
     }
}
