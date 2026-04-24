package ArrayPrograming;

public class WhileLoopTest {
    public static void main(String [] args ){
        //When do not know no of iterations we use While loop.

        int [] array = {10,20,30,40,50,60,70,80};
        int i = 0;
        // length of this array is ===> 8
        // but starting index from ===> 0
        // 0 To 7 total Length is  ===> 8

        while(i < array.length){

            System.out.println("Element Present in  index "+ i +" is "+array[i]);
            i++;
        }


        System.out.println("=================================>");

        int  j = array.length-1;

         while (j >= 0){

             System.out.println("element present index "+j+" is "+array[j]);
             j--;

         }





    }
}
