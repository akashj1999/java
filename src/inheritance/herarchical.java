package inheritance;

public class herarchical {

    void show(){

        System.out.println("class A : show ()");

    }
}

class B extends herarchical {


    void test(){
        System.out.println("class b : show b ()");
    }
}


class C extends herarchical {


    void last (){
        System.out.println("last c");

    }
}
 class test{
    public static void main(String[]args){

        B sc = new B ();
        sc.show();
        sc.test();

        C sd = new C();
        sd.show();
        sd.last();

    }
}