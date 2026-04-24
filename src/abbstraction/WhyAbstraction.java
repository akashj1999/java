package abbstraction;

//Abstraction is like contract =>

abstract class UseAbstraction{

    abstract void eat();//Declaration

    void show(){
        System.out.println("This is non abstract method");
    }

}

class IndianWayOfEating extends UseAbstraction{

    @Override
    void eat(){ //Provide Implementation to the abstract methods of parent class
        System.out.println("Indian use hands to eat their food");
    }


}

class WesternWayOfEating extends UseAbstraction{

    @Override
    void eat(){
        System.out.println("Western people use fork/spoon to eat food");
    }

}




public class WhyAbstraction{


}
