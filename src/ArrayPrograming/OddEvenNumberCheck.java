package ArrayPrograming;

public class OddEvenNumberCheck {
    public static void main(String [] args){
        // Number divisible by 2 ====> Even  2 4 6 8 10 22 44 48 52 56 98
        // number is not divisible by 2 ===> Odd   1 3  5 7 9 11 13 23 45 55 75 77 79 99
         // this is a if else control statement program.
        int i = 50;

        if(i % 2 ==0){
            System.out.println(i+" is a even number ");

        }else {
            System.out.println(i+" is odd number");
        }


        //for loop program
        //

        int [] array = {32,43,44,42,65,90,88};

         for(int y = 0; y < array.length; y++){

             if(array[y] % 2 == 0){
                 System.out.println("value at index "+ y +" is even number "+array[y]);

             }else {
                 System.out.println("value at index "+y +" is odd number "+array[y]);
             }

         }


    }
}
