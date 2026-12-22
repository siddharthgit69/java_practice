class A implements Runnable{
    public void run(){
        for(int i = 0 ; i < 11 ; i++){
            System.out.print(i+" ");
        }
    }
}
class test{
    public static void main(String args[]){
        A obj = new A();

        Thread t1 = new Thread(obj);
        Thread t2 = new Thread(obj);

        t1.start();
        t2.start();
    }
}