package StringClass;

public class DummyString {

    public static void main (String [] args) {

        String s1 = "100000";
        String s2 = "c";
        String s3 = "true";
        String s4 = "22112323.55f";


//Using String literals
//first it will check whether that object is preset in string constant pool or not.
//if the object is present then it will refer to the same object else it will create a new object.


        String a = "java";
        a = a.concat("program");

        String b = "java";

        String c = "java";

        //Using new keyword
        //It will always creates a new object in heap memory whether that object is present or not in heap.

        String d = new String("java");
        String e = new String ("java");



    }
    }