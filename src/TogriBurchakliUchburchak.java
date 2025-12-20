public class TogriBurchakliUchburchak {

    private double a;
    private double b;
    private double c;

    public TogriBurchakliUchburchak(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public TogriBurchakliUchburchak(long a, long b, long c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public TogriBurchakliUchburchak(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double yuza() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public double perimetr() {
        return a + b + c;
    }
}
