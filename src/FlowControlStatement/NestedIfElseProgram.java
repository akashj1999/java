package FlowControlStatement;

public class NestedIfElseProgram {

    public static void main(String [] args){

        boolean  ItsRaining = true;
        String   dayOfWeek   = "sat";

        if(ItsRaining){

            if (dayOfWeek.equals("sat")) {
                System.out.println("let;s go to trek");

            }else{
                System.out.println("it's not a weekend, so i need to work on office time");

            }

            }else {
                 System.out.println("do not plan any trek");
        }
        }
    }


    class EvenOD{

    public static void main (String [] args){

        int num = 11;
            if (num >= 0){
                if(num % 2 == 0){
                    System.out.println(num+" is even");
                }else{
                    System.out.println(num+" is odd");
                }
            }else{
                System.out.println(num+"negative number is enter is enter");
            }
    }

    }