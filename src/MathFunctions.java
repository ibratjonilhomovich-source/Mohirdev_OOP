public class MathFunctions {

    public static double PI;
    public static double E;

    public MathFunctions(double pi, double e) {
        MathFunctions.PI = pi;
        MathFunctions.E = e;
    }

    public static double doiraYuzi(double r) {
        return PI * r * r;
    }

    public static double eDarajasi(double a) {
        return Math.pow(E, a);
    }

    public static double uchburchakYuzi(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
