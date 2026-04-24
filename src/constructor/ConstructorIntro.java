package constructor;

public class ConstructorIntro {

    ConstructorIntro(){
        System.out.println("This is constructor");
    }

    public static void main(String [] args){
        ConstructorIntro obj = new ConstructorIntro();
        obj.test();

    }

    void test(){
        System.out.println("This is normal method");
    }
}
