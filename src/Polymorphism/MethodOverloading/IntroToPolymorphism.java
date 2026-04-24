package Polymorphism.MethodOverloading;

public class IntroToPolymorphism {
    int addition(int a, int b) {
        int c = a + b;
        return c;

    }

    int addition(int a, int b, int c ,int d){
        int e = a + b + c + d;
        return e;
    }

    public static void main(String [] args ){

        IntroToPolymorphism  obj = new IntroToPolymorphism();
        int result = obj.addition(100, 200);
        int result1 = obj.addition(100, 200, 300, 400 );
        System.out.println("Adddition of 2 Numbers is "+result);
        System.out.println("Addition of number 4 parameters is "+result1);
    }
}




