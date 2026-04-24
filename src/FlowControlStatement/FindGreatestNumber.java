package FlowControlStatement;

public class FindGreatestNumber {

    public static void main(String [] args){

        int a = 200, b = 250, c = 150;

        if(a >= b && a >= c){
            System.out.println("a is Greatest number");
        }else if(b >= a && b >= c){
            System.out.println("b is greatest number");
        }else{
            System.out.println("c is greatest");
        }
    }
}
