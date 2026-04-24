package ArrayPrograming;

public class CopyArrayFromAnotherArray {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};

        int[] newArray = new int [arr.length];


        for (int i = 0; i < arr.length; i++) {
            newArray[i] = arr[i];

        }
        //copy elements from arr to array.
        for (int i = 0; i < newArray.length; i++) {
            System.out.println("elements present in index " + i + " is " + newArray[i]);

        }
    }
}

