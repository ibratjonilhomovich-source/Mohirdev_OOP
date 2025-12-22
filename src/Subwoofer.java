public class Subwoofer extends Sounds {

    private int bassLevel;

    public Subwoofer(String brand, int power, int volumeLevel, int bassLevel) {
        super(brand, power, volumeLevel);
        this.bassLevel = bassLevel;
    }

    public int getBassLevel() {
        return bassLevel;
    }
}
