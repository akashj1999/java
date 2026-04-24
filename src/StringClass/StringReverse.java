package StringClass;

public class StringReverse {
    public static void main(String[]args){

        String s = "abcd"; // length 4
        //a b c d
        //0 1 2 3

        //String is array characters

        char[] charArray = s.toCharArray();
        String result = "";
        //charAt()
        /*for(int i = charArray.length - 1; i >= 0; i--){
        result = result + charArray[i]

        }
         */
        for(int i = charArray.length - 1; i >= 0; i--){
            result = result + s.charAt(i);
        }

        System.out.println("result is "+result);
    }
}
