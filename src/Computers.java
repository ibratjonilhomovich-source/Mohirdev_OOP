public class Computers extends Electronics {

    private String processor;
    private int ram;

    public Computers(String brand, int power, String processor, int ram) {
        super(brand, power);
        this.processor = processor;
        this.ram = ram;
    }

    public String getProcessor() {
        return processor;
    }

    public int getRam() {
        return ram;
    }
}
