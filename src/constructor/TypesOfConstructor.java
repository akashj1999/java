package constructor;
/*Types of constructor
  1)parameterized.
  2)No-argument constructor.*/

public class TypesOfConstructor {

    int a;

    String name;

    TypesOfConstructor(){

        System.out.println("This is No-arg Constructor");
    }

    TypesOfConstructor(int b, String s){
     /* this.a = b;
      this.name = s;*/
        System.out.println("This is 2 arg Constructor");
    }

    TypesOfConstructor(int b,String s,boolean n){
        System.out.println("This is 3 parameterized constructor");
    }

    public static void main(String [] args){

        TypesOfConstructor obj1 = new TypesOfConstructor();
        TypesOfConstructor obj2 = new TypesOfConstructor(100,"test");
        TypesOfConstructor obj3 = new TypesOfConstructor(1000,"java",true);
    }
}
