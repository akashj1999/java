package constructor;


class ConstructorSuperParent{
    ConstructorSuperParent(){
        System.out.println("No- arg constructor ConstructorSuperParent == 6");
    }

    ConstructorSuperParent(int a){
        System.out.println("parameterized constructor of ConstructorSuperParent ==  10");
    }
}



public class ConstructorSuper extends ConstructorSuperParent{

    ConstructorSuper(){
        super(100);

        System.out.println("No-arg Constructor of ConstructorSuper == 20");

    }
    public static void main(String [] arg){
        ConstructorSuper obj = new ConstructorSuper();

    }
}
