package Polymorphism.MethodOverriding;

class RunTimeParent {

    void test() {
        System.out.println("Parent class method");
    }


}




public class WhyRunTimePolymorphismChild extends RunTimeParent {

    @Override
    void test(){
        System.out.println("Child class method");

    }

    public static void main(String [] args){

        //upcasting
        RunTimeParent parent  = new WhyRunTimePolymorphismChild();
//RunTimeParent is a reference parent class || WhyRunTimePolymorphismChild is object of child class.
        parent.test();
    }

}

