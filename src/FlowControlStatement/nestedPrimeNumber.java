package FlowControlStatement;

public class nestedPrimeNumber {

    public static void main ( String [] args ){

        int num = 13;
        int  i  = 2 ;
        boolean isPrime = true ;

          if(num > 1){
              if(num == 0){
                  isPrime  = true ;


              }else{
                  if(num % 2 == 0){
                      isPrime = false;


                  }else{
                      if(num % 3 == 0){
                          isPrime = false;

                      }else if (num % 5 == 0 && num != 5 ){
                           isPrime = false;

                      }else{
                           isPrime = true;
                      }
                  }
              }
              if(isPrime){
                  System.out.println(num+" is a prime no");

              }else{
                  System.out.println(num+" is not a prime number");

              }
          }else{
              System.out.println(num+" is a not prime no2");
          }
    }
}
