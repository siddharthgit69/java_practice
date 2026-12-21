interface animal{
    void sound();
}
class dog implements animal{
    public void sound(){
        System.out.print("Dog Barks\n");
    }
}
class cat implements animal{
    public void sound(){
        System.out.print("Cat Meows");
    }
}
class test{
    public static void main(String args[]){
        animal a;
        a = new dog();
        a.sound();

        a = new cat();
        a.sound();
    }
}