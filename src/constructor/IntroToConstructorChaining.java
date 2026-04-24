package constructor;

class ParentConstructor{

    ParentConstructor(){
        System.out.println("Constructor of ParentConstructor of class");
    }
}

public class IntroToConstructorChaining extends ParentConstructor{

    IntroToConstructorChaining(){
        System.out.println("Constructor of IntroToConstructorChaining");

    }
    public static void main(String [] args){

        IntroToConstructorChaining obj = new IntroToConstructorChaining();
    }

}
