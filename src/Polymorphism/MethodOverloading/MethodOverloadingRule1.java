package Polymorphism.MethodOverloading;

public class MethodOverloadingRule1 {

    int add(int a, int b){
        return 0;
    }

    int add(int a,int obb, int name){ // Number of Parameters: Different quantities of parameter.
        return 100;
    }

    long add(long a,int obb, long name){//Types of parameters: parameters of varying data types.
        return a+obb+name;
    }

    int add(long rrr, long obb, int name){//order of parameters : Sequence of data types of parameters differing.
        System.out.println("line number 19");
        return 100;
    }

    public static void main(String [] args){
        MethodOverloadingRule1 obj = new MethodOverloadingRule1 ();
        obj.add(50000l, 100,100l);

    }

}
