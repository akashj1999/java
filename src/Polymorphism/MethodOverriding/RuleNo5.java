package Polymorphism.MethodOverriding;
//A method declared  final cannot be Overriding.
//Final is like constant.
class Rule5Parent {

     void test() {         //    final test (if you add final keyword then cannot override  it can be  error){}


    }
}




public class RuleNo5 extends Rule5Parent{

   @Override
   void test(){

    }
}
