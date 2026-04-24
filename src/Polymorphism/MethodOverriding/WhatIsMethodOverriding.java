package Polymorphism.MethodOverriding;

class parent {

    int addition(int a, int b) {
        return a + b;
    }

    void test() {

        System.out.println("parent class method");
    }

}

class parentchild extends parent{
    @Override
    int addition(int a, int b){
        return a + b + 220 + 3000;
    }
}


public class WhatIsMethodOverriding extends parent {
    @Override
    int addition(int a , int b ){
        return a + b + 100 + 200;
    }
}
