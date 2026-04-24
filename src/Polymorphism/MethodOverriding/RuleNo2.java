package Polymorphism.MethodOverriding;
//The argument list/method signature must be exactly same
//as that  of the overriding/parent class method.

class RuleNo2Parent{
    void Dummy(int a, String b){
        System.out.println("Dummy method of parent class takes 2 args");
    }

}


public class RuleNo2 extends RuleNo2Parent{
    @Override
    void Dummy(int a, String b){
        System.out.println("Dummy method of child class takes 2 args ");
    }

}
