public class MathFunctions2 {

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static double sub(double a, double b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static int div(int a, int b) {
        if (b == 0)
            throw new ArithmeticException("0 ga bo‘lish mumkin emas");
        return a / b;
    }

    public static double div(double a, double b) {
        if (b == 0)
            throw new ArithmeticException("0 ga bo‘lish mumkin emas");
        return a / b;
    }

    public static int abs(int a) {
        return Math.abs(a);
    }

    public static double abs(double a) {
        return Math.abs(a);
    }

    public static int pow(int a) {
        return a * a;
    }

    public static double pow(double a) {
        return Math.pow(a, 2);
    }
}
