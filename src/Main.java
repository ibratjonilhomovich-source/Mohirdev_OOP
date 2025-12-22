import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

//        ConstructorLesson constructorLesson = new ConstructorLesson();
//        ConstructorLesson constructorLesson2 = new ConstructorLesson(1, "Salom dunyo!");
//        ConstructorLesson constructorLesson3 = new ConstructorLesson(2, "Salom Mohirdev");
//
//        constructorLesson2.print();
//        constructorLesson3.print();
//
//
//        Car car = new Car("Qora", "BMW", new BigDecimal("50000000"), true);
//        car.infoCar();
//
//        TogriBurchakliUchburchak t1 = new TogriBurchakliUchburchak(3, 4, 5);
//
//        TogriBurchakliUchburchak t2 = new TogriBurchakliUchburchak(3L, 4L, 5L);
//
//        TogriBurchakliUchburchak t3 = new TogriBurchakliUchburchak(3.5, 4.2, 5.1);
//
//        System.out.println(t1.yuza());
//        System.out.println(t2.perimetr());
//        System.out.println(t2.yuza());
//        System.out.println(t3.yuza());
//
//        Point point = new Point(3, 4, 5);
//        point.print();

        MathFunctions mathFunctions = new MathFunctions(3.14159, 2.71828);

        System.out.println("Doira yuzi: " + MathFunctions.doiraYuzi(5));
        System.out.println("E^n: " + MathFunctions.eDarajasi(3));
        System.out.println("Uchburchak yuzi: " + MathFunctions.uchburchakYuzi(3, 4, 5));
    }
}