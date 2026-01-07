public class DasturlashUz {
    public static void main(String[] args) {
        System.out.println("Hozirgi thread-ning nomi: " + Thread.currentThread().getName());

        System.out.println("Main start");

        MyThread myThread = new MyThread();
        myThread.start();

        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + " ishladi - " + i);
        }

        System.out.println("Main end");
    }
}