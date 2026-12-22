class A extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
    public static void main(String[] args) {
        A t1 = new A();
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
    }
}
