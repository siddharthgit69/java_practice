class A extends Thread{
    public void run(){
        for(int i = 0 ;  i < 11 ; i++){
            System.out.print(i+" ");
        }
    }
}
public class test{
    public static void main(String args[]){
        A t1 = new A();
        A t2 = new A();

        t1.start();
        t2.start();
    }
}