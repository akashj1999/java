package Basicjavacoding;

import java.sql.SQLOutput;

public class HowToCreateMethod {

    //note; When you dont want to return anything method from use keyword void.
    //when we have   return type as void, we do not need to write return statement in that method.
    //when we have method return type as anything other than void,we must write return statement in that method.
    //meaning of void keyword is it return nothing

    //syntax1
    //no_return_type method()


    void method1(){
        System.out.println("This is called method in java");
        int a = 30;
        int b = 70;
        int c = a + b;
        System.out.println(a + b);
    }
}

