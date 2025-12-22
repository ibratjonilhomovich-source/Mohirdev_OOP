public class Trapezium extends GeometricFigure{

    private double sideA;
    private double sideB;
    private double height;

    public Trapezium(double sideA, double sideB, double height){
        this.sideA = sideA;
        this.sideB = sideB;
        this.height = height;
    }

    public double area(){
        return (sideA + sideB) + height / 2;
    }
    public double perimeter(){
        return sideA + sideB + 2 * height;
    }
}
