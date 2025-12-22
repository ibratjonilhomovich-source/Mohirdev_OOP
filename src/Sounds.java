public class Sounds extends Electronics {

    private int volumeLevel;

    public Sounds(String brand, int power, int volumeLevel) {
        super(brand, power);
        this.volumeLevel = volumeLevel;
    }

    public int getVolumeLevel() {
        return volumeLevel;
    }
}
