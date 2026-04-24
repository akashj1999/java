package constructor;
//When Developer writes a parameterized constructor
// then JVM will not provide you no-arg constructor in class.
public class DevWritesConstructor{

    DevWritesConstructor(int a,int b){
        System.out.println("Parameterized constructor");

    }

    DevWritesConstructor(){

    }
    public static void main(String [] args){

        DevWritesConstructor obj = new DevWritesConstructor();
    }
}
