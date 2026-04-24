package acm1;

public class acm1{

    private void PrivateMethod_acm1(){
        System.out.println("This is private method of public class");

    }
    void defaultMethod(){
        System.out.println("This is default method of public class");
    }
}

class acm1NonPublicClass_acm1 extends acm1{

    private void PrivateMethod22() {
        System.out.println("this is private of default class");

    }
        public static void main(String [] args){

        acm1NonPublicClass_acm1 obj = new acm1NonPublicClass_acm1();
        obj.defaultMethod();//default method in subclass
    }
}

class NonSubclass{
    public static void main(String [] args){

        acm1 obj = new acm1();
        obj.defaultMethod();//default method in non subclass mean without parent child relationship.
    }

}