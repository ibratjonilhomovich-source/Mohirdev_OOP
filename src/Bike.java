public class Bike  extends Vehicle{

    public void run(){
        System.out.println("Bike running!");
    }

    public static void main(String[] args) {
        Bike  bike = new Bike();
        bike.run();
    }
}
