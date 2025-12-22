public class Bike2 extends Vehicle{
    public void run(){
        System.out.println("Bike2 running!");
    }

    public static void main(String[] args) {
        Bike2 obj = new Bike2();
        obj.run();

        Vehicle obj2 = new Bike();
        obj2.run();
    }
}
