abstract class dog{
    abstract void sound();
    void eat(){
        System.out.print(" Dog Eats");
    }
}

class sound extends dog{
    void sound(){
        System.out.print("Dog Barks\n");   
    }
}
public class test{
    public static void main(String args[]){
        sound s = new sound();
        s.sound();;
        s.eat();
    }
}