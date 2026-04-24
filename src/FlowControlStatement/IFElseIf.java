package FlowControlStatement;

public class IFElseIf {

    public static void main(String [] args) {

        int tShirtSize = 50;

        if (tShirtSize >= 48) {
            System.out.println("T-Shirt size is XXl");
        } else if (tShirtSize >= 46 && tShirtSize < 48){
            System.out.println("T-Shirt size is XL");
        }else if (tShirtSize >= 42 && tShirtSize < 44){
            System.out.println("T-Shirt size is L");
        }else if(tShirtSize >= 40 && tShirtSize < 42){
            System.out.println("T- Shirt size is M");
        }else if(tShirtSize >= 36 && tShirtSize < 38){
            System.out.println("T-Shirt size is S");
        }else if(tShirtSize >= 34 && tShirtSize < 36){
            System.out.println("T-Shirt size is XS");
        }else{
            System.out.println("please provide volid shirt Size");
        }


        }
    }