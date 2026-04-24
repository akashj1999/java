package FlowControlStatement;

public class IfElseIFAdvance {

    //Merit                 marks > 90
    //first class           marks > 75 && marks < 90
   //second clas           marks > 45 && marks < 75
   //fail                   marks < 45

public static void main(String [] args){

    int marks = 45;

    if(marks >= 90){
        System.out.println("you are into merit");

    } else if (marks >= 75 && marks < 90){
            System.out.println("you are first class");

    }else if (marks < 75 && marks >=  45){
        System.out.println("you are second class");

    }else{
        System.out.println(" you are fail");
    }
}
}

class year {
    /*  && , Logical And: returns true when all condition are true.
        || , Logical OR : returns true if at least one condition is true.
        !  , Logical Not : returns true when a condition is false and vice versa.
     */
    public static void main(String [] args ){

        int year = 2024;

        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("leap year");

        }else {
            System.out.println("not leap year");
        }
    }
}