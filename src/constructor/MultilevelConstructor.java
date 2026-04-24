package constructor;

class ConstructorGP{

    ConstructorGP(){
        System.out.println("Constructor of ConstructorGP class");
    }
}

class ConstructorParent extends ConstructorGP{

    ConstructorParent(){

        System.out.println("Constructor of ConstructorParent class");
    }
}

public class MultilevelConstructor extends ConstructorParent{

    MultilevelConstructor(){
        System.out.println("Constructor of MultilevelConstructor class");
    }
    public static void main(String [] args){
        ConstructorParent obj = new ConstructorParent();
    }

}
