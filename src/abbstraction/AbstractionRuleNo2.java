package abbstraction;
//2)If we define any abstract method in a class, then that class must be an abstract class.
//3)3)We can not create an object of abstract class.
public class AbstractionRuleNo2 {





}


 abstract class Rule2Abstraction{

    abstract void test();

    public static void main(String [] args){

        AbstractionRuleNo2 obj = new AbstractionRuleNo2();//parent class object and non-abstract class.

      //  Rule2Abstraction obj1 = new Rule2Abstraction(); //We can not create an object of abstract class.
    }

}