public class PC extends Computers {

    private boolean hasMonitor;

    public PC(String brand, int power, String processor, int ram, boolean hasMonitor) {
        super(brand, power, processor, ram);
        this.hasMonitor = hasMonitor;
    }

    public boolean hasMonitor() {
        return hasMonitor;
    }
}
