package Polymorphism.Casting;

class Casting{

    void test(){
        System.out.println("parent class method");

    }
}



public class MethodOverrideCasting extends Casting{

    @Override
    void test(){
        System.out.println("child class method");
    }
}

class testCode{
    public static void main(String [] args){

        Casting parent = new MethodOverrideCasting();
        parent.test();
    }
}