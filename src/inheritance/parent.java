package inheritance;

public class parent {
    void car() {
        System.out.println("nexon is a car");
    }

}
class child extends parent {
    void tata(){
        System.out.println("tata is car");
    }
}

class inheritanceExample{
    public static void main(String [] args){
        child obj = new child();
        obj.car();
        obj.tata();
    }
}


