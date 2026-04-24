package ArrayPrograming;

public class ArraySwapPosition {

    public static void main(String [] args){
        int[] arr = {60,30};
        //arr[0] = 60;
        //arr[1] = 30;

        //if value of 0 index is greater than value of 1 index element swap the positions.

        int temp = 0;

        if (arr[0] > arr[1] ){
            temp = arr[0];     // temp = 60
            arr[0] = arr[1];   //
            arr[1] = temp;     //
            System.out.println("Swap the element in given array");

        }else {
            System.out.println("no need to swap element");


        }
            for(int i = 0; i < arr.length; i++){

                System.out.println("Element in array are "+arr[i]);

            }



    }
}
