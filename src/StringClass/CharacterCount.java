package StringClass;

public class CharacterCount {
    public static void main(String [] args){

        String s = "abcdabcdab";

        int count = 0;
        //char a count? char apresent 3 times

        for(int i = 0; i < s.length(); i++){

            if(s.charAt(i) =='a'){
                count++;
            }
        }

        System.out.println("char a is present "+ count + " times ");

    }
}
