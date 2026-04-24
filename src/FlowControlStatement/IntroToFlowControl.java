package FlowControlStatement;

public class IntroToFlowControl {

    public static void main (String [] args){
           // When value is greater than 100 print test statement
        // if (Expression () or Condition which gives us boolean result){}

        int a = 100;

        if (a > 100){
            System.out.println("test statment");
        }
        int s = 44;

          if (s > 43){
              System.out.println("s");
          }


          int VoterAge = 18;

            if (VoterAge >= 18){
                System.out.println("you are eligible for vote");
            }
    }
}
 class IFStatement{

    public static void main(String [] args){

        int age = 17;
         //if age is greater than 18 print message that ypu can vote.
        //if age is less than 18 print message that you can vote.

         if (age > 18){
             System.out.println("you can vote");
         }
         if (age < 18){
             System.out.println("you cannot vote");
         }
    }
 }