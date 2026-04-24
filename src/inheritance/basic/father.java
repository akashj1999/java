package inheritance.basic;

public class father {
    void show(){
        System.out.println("this is parent class");
    }
    int a = 0;
}
class son extends father{
    void display (){
        System.out.println("this is son class");
    }
}
class grandchild{
    public static void main(String [] args){
        son obj = new son();
        obj.display();
        obj.show();
    }
}