package ExceptionHandling;

public class ExceptionStackTrace {

    public static void main(String [] args){

        ExceptionStackTrace obj = new ExceptionStackTrace();
        obj.test2();

    }

    void test1(){
        ExceptionTest anotherClass = new ExceptionTest();
        anotherClass.dummy();
    }

    void test2(){
        System.out.println("This is test2 method");
        test1();
    }

}

class ExceptionTest{

    void dummy(){
        int a = 100 / 0;
        System.out.println("Dummy method of exception Class");
    }
}


