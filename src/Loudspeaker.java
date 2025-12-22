public class Loudspeaker extends Sounds {

    private boolean isWireless;

    public Loudspeaker(String brand, int power, int volumeLevel, boolean isWireless) {
        super(brand, power, volumeLevel);
        this.isWireless = isWireless;
    }

    public boolean isWireless() {
        return isWireless;
    }
}
