package StringClass;

public class StringHashCodeTest {
    //hashCode is like unique identifier of an object.
    //memory adress

    public static void main(String [] args){
        StringHashCodeTest obj = new StringHashCodeTest();
        System.out.println("Hashcode of obj is"+obj.hashCode());

        String s = "java"; // SCP
        System.out.println("HAshCode of s is "+s.hashCode());

        String s1 = new String("java"); // Heap
        System.out.println("Hashcode of s1 is"+s1.hashCode());

        boolean t = (s == s1);
        System.out.println("Rsult is "+t);// false

    }
}
