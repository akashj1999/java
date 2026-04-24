package FlowControlStatement;

public class NestedPOsitiveNegative {

    public static void main(String [] args ){

        int num1 = 15;
        int num2 = -8;

         if (num1 >= 0){
             if(num1 == 0){
                 System.out.println("is zero");

             }else{
               System.out.println  (num1+" is positive");//
             }

         }else {
             System.out.println(num1+" is negative");
         }

         if (num2 >= 0){
             if(num2 == 0){
                 System.out.println(num2+" is zero");

             }else{
                 System.out.println(num2+" is positive");
             }

         }else{
             System.out.println(num2+"is negative");//
         }
    }
}
