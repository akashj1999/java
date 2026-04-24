package ArrayPrograming;

public class ArrayElementItretion {

    public static void main(String [] args ){

        int[] array = {10,20,30,40,50,60,70,80};

       System.out.println(array [7]);

       //10 20 30 40 50 60 70 80
       //0  1  2  3  4  5  6  7   // index starting from 0 but length  is 8.

        for(int i = 0; i < array.length; i++ ){


            System.out.println("Element present at index "+ i +" is "+array[i]);
           //  System.out.println("Element present at index "+ i +" is" +array[i]);
        }




    }
}
