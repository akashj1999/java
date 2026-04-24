package constructor;

public class IntroToThis {
    IntroToThis(){
        this(100 ,"java", 100000);

        System.out.println("no-arg constructor");
    }

    IntroToThis(int a){
        System.out.println("1 arg constructor");
    }

    IntroToThis(int a,String b,long l){

        System.out.println("3 arg constructor");
    }

    public static void main(String [] args){

        IntroToThis obj = new IntroToThis();
    }
}
