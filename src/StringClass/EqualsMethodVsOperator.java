package StringClass;

public class EqualsMethodVsOperator {
    public static void main(String[] args){
      //   equals()    VS   == Operator

      // equal method check for contents of an objects
      // == will check memory address.

        String s1 = new String("java"); // Heap

        String s2 = "java"; // SCP(String constant pool).

        boolean usingEqualMethod = s1.equals(s2); // true
        System.out.println("Using equals Method");

        boolean usingOperator = (s1 == s2); // false
        System.out.println("Using equals Operator"+usingOperator);
    }
}
