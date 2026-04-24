package StringClass;

public class StringHashCodeConstructor {

    int age;
    String name;

    StringHashCodeConstructor(){

    }

    StringHashCodeConstructor(int age1, String name1){
        this.age = age1;
        this.name = name1;

    }

    public static void main(String[]args){

        StringHashCodeConstructor obj = new StringHashCodeConstructor();
        System.out.println("hashCode of obj is"+obj.hashCode());


        StringHashCodeConstructor obj1 = new StringHashCodeConstructor();
        System.out.println("hashCode of obj1 is"+obj.hashCode());
    }
}
