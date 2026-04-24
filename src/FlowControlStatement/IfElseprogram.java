package FlowControlStatement;

public class IfElseprogram {

    public static void main(String[] args) {

        int age = 17;

        if (age >= 18) {

            System.out.println("you are eligible for vote");

        } else {
            System.out.println("you are not eligible");
        }


        boolean isItRaining = false; //if its raining open umbrella else do not open it.

        if (isItRaining) {

            System.out.println("open your umbrella");

        }else {
             System.out.println("it's not raining so we don't need umbrella");

        }

    }
}