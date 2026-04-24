package inheritance;

public class person {
    String name = "rohit";
    int age = 25;
    void displayInfo(){
        System.out.println("name: ");
        System.out.println("age : ");

    }
}
class student extends person {
    int rollNo = 100;
    void showStudent(){

        System.out.println("Roll NO: " + rollNo);
    }

}
 class main {
    public static void main(String [] args){
        student obj = new student ();
        obj.displayInfo();
        obj.showStudent();

    }
}