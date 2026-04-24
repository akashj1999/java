package ArrayPrograming;

class SecondWayReverseSorting {
    public static void main(String[] args) {

        int[] array = {30, 10, 90, 20, 60, 40, 50, 80, 70};


        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {
                int temp = 0;
                if (array[i] > array[j]) {
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        for (int i = 0; i < array.length; i++){
            System.out.println("Element present at index after copying element "+ i +" is "+array[i]);
        }
    }
}


public class ArrayReverseOrderSorting {
    public static void main(String[] args) {

        int[] array = {30, 10, 90, 20, 60, 40, 50, 80, 70};

        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                int temp = 0;
                if (array[i] < array[j]) {
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }

            }
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println("Element present at index after copying element " + i + " is " + array[i]);
        }
    }
}