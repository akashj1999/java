package ExceptionHandling;

public class SingleTryMultipleCatch {
    public static void main(String[] args) {

        try {
            int a = 100 / 10; //Arithmetic Exception
            int[] arr = new int[10];
            arr[1] = 100; //AIOB
            SingleTryMultipleCatch obj = new SingleTryMultipleCatch();
            obj = null;
            System.out.println("What will happen to this line");
            obj.dummy();//NPE

        } catch (ArithmeticException ae) {
            System.out.println("Got ArithmeticException");

        } catch (NullPointerException npe) {
            System.out.println("Got NullpointerException");

        } catch (ArrayIndexOutOfBoundsException IndexOutOfBoundsEXception) {
            System.out.println("Got ArrayIndexOutOfBoundsEXception");

        } catch (RuntimeException re) {
            System.out.println("Got RuntimeException");

        } catch (Exception ex) {
            System.out.println("Got Generic Exception");

        }

    }
  void dummy (){
        System.out.println("Dummy method");
    }
}

