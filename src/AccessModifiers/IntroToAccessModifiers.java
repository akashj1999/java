package AccessModifiers;


class parent{
    private void test(){
        System.out.println("Test method of parent class");

    }
     void show(){
        System.out.println("show method of parent class");

     }
     public static void main(String [] args){
        parent obj = new parent();
        obj.test();

     }
}

public class IntroToAccessModifiers extends parent{
    public static void main(String [] args){
        parent obj2 = new parent();
        //obj2.test();//you can't access a private method to another private method access only same class

        IntroToAccessModifiers obj = new IntroToAccessModifiers();
        obj.show();
      //  obj.test();//you can't access a private method to another private method access only same class
    }
}
