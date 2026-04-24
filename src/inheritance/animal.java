package inheritance;

public class animal {

    void eat(){

        System.out.println("parent class method");
    }

}
class Tiger extends animal{

    void bark(){

        System.out.println("child class");

    }

}
class elephant extends animal{

}