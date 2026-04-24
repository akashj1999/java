package ArrayPrograming;

public class ArrayIntro{
    public static void main(String [] args){
        int a = 10; // This variable

        // Multiple value store in single variable.
        //Array is index based data structure.
        //Syntax creation.
        //1 Syntax

        //Datatype [] arrayName  = new Datatype [size]
           int[] array = new int[10];
           array[0] = 10;
           array[1] = 30;
           array[2] = 40;
           array[3] = 50;
           array[4] = 60;
           array[5] = 70;
           array[6] = 80;
           array[7] = 90;
           array[8] = 100;
           array[9] = 20;

           System.out.println("print array element size "+array.length);
           System.out.println("your element present index is "+array[2]);


         //2 Syntax
            int[] array1 = {10,20,30,40,50,50,60,70,80,90};
             System.out.println("print values "+array1.length);
             System.out.println("your print element is "+array1[1]);


            String[] names = {"java", "program","devlopment"};

          short s = 100;
          int b = s;  // widening // casting converting 1 data type into another.






    }
}
