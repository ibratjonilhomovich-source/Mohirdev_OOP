import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        ConstructorLesson constructorLesson = new ConstructorLesson();
        ConstructorLesson constructorLesson2 = new ConstructorLesson(1, "Salom dunyo!");
        ConstructorLesson constructorLesson3 = new ConstructorLesson(2, "Salom Mohirdev");

        constructorLesson2.print();
        constructorLesson3.print();

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");


        Car car = new Car("Qora", "BMW", new BigDecimal("50000000"), true);
        car.infoCar();

        TogriBurchakliUchburchak t1 = new TogriBurchakliUchburchak(3, 4, 5);

        TogriBurchakliUchburchak t2 = new TogriBurchakliUchburchak(3L, 4L, 5L);

        TogriBurchakliUchburchak t3 = new TogriBurchakliUchburchak(3.5, 4.2, 5.1);

        System.out.println(t1.yuza());
        System.out.println(t2.perimetr());
        System.out.println(t2.yuza());
        System.out.println(t3.yuza());

        Point point = new Point(3, 4, 5);
        point.print();

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");


        MathFunctions mathFunctions = new MathFunctions(3.14159, 2.71828);

        System.out.println("Doira yuzi: " + MathFunctions.doiraYuzi(5));
        System.out.println("E^n: " + MathFunctions.eDarajasi(3));
        System.out.println("Uchburchak yuzi: " + MathFunctions.uchburchakYuzi(3, 4, 5));

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");


        Xirurg xirurg = new Xirurg("Shokir", "Xirurg", 31, "Darmon Service", "Yurak");
        Lor lor = new Lor("Shermat", "LOR", 30, "Kunda keling davo", "Burun, quloq, tamoq");

        xirurg.holati();
        xirurg.operatsiya();

        lor.holati();
        lor.korik();

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");

        Laptop laptop = new Laptop("Dell", 65, "Intel i7", 16, 8);
        Subwoofer sub = new Subwoofer("Sony", 200, 80, 90);

        System.out.println(laptop.getBrand());
        System.out.println(sub.getBassLevel());

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");

        System.out.println(MathFunctions2.add(5, 3));
        System.out.println(MathFunctions2.add(2.5, 4.3));

        System.out.println(MathFunctions2.sub(10, 4));
        System.out.println(MathFunctions2.multiply(3, 6));

        System.out.println(MathFunctions2.div(20, 5));
        System.out.println(MathFunctions2.abs(-12));

        System.out.println(MathFunctions2.pow(7));
        System.out.println(MathFunctions2.pow(2.5));

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");

        GeometricFigure geometricFigure = new Triangle(3, 4, 5);
        GeometricFigure geometricFigure2 = new Rectangle(4, 6);
        GeometricFigure geometricFigure3 = new Trapezium(6, 10, 4);

        System.out.println(geometricFigure.area());
        System.out.println(geometricFigure.perimeter());
        System.out.println(geometricFigure2.area());
        System.out.println(geometricFigure2.perimeter());
        System.out.println(geometricFigure3.area());
        System.out.println(geometricFigure3.perimeter());

        System.out.println("////////////////////////////////////////////////////////////////////////////////////////////////////////////");

        Animal dog = new Dog("Olapar");
        Animal cat = new Cat("Momiqvoy");
        Animal duck = new Duck("MagDuck");

        System.out.println(dog.getName());
        dog.sound();

        System.out.println(cat.getName());
        cat.sound();

        System.out.println(duck.getName());
        duck.sound();

    }
}