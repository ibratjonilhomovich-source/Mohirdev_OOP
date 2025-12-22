public class PrintableImpl implements Printable {
    @Override
    public void print() {
        System.out.println("Hello interface");
    }

    public static void main(String[] args) {
        Printable p = new PrintableImpl();
        p.print();
        p.msg();

    }
}
