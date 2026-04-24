package ArrayPrograming;

public class ArraySortingProgram {

    public static void main(String[] args) {

        int[] array = {30, 10, 90, 20, 60, 40, 50, 80, 70};

        //   30 10 90 20 60 40 50 80 70
        //   0  1  2  3  4  5  6  7  8

        for (int i = 0; i < array.length; i++){

            for(int j = i + 1; j < array.length; j++){
                int temp =0;
                if(array[i] > array[j]){
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;

                }
            }

        }

        for(int i = 0; i < array.length; i++){
            System.out.println("Element present at index after copying elements" + i + " is "+array[i]);
        }
    }
}