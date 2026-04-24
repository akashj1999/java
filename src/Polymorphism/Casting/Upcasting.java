package Polymorphism.Casting;

class UpcastingParent{

    void show(){


    }

}


public class Upcasting extends UpcastingParent{

    public static void main(String [] args){

        UpcastingParent child = new Upcasting(); //upcasting

        Upcasting p = (Upcasting) new UpcastingParent(); //Down casting

    }

}
