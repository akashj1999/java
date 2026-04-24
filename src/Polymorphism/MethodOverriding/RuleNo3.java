package Polymorphism.MethodOverriding;
//Return type must be same for both parent and child class methods
//-> Primative data types

class RuleNo3Parent{

    int addition(int a, int b){
        return a + b;

    }
}

public class RuleNo3 extends RuleNo3Parent{

    @Override
    int addition(int a, int b){
        return a + b;
    }
}
