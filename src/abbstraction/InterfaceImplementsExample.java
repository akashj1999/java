package abbstraction;
interface A1{

    void Dummy();

}

interface A2{

    int addition(int a,boolean b);

    int multiply(int a,int b);

}


public class InterfaceImplementsExample implements A1{

    @Override
   public void Dummy(){

    }
}
