public class Laptop extends Computers {

    private int batteryLife;

    public Laptop(String brand, int power, String processor, int ram, int batteryLife) {
        super(brand, power, processor, ram);
        this.batteryLife = batteryLife;
    }

    public int getBatteryLife() {
        return batteryLife;
    }
}
