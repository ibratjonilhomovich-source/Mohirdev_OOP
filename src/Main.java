import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Car car = new Car();
        car.setModel("BMW");
        car.setRang("Qora");
        car.setAvtomat(true);
        car.setNarx(new BigDecimal("5000000000"));

        System.out.println(car.getModel());

        TogriBurchakliUchburchak uchburchak = new TogriBurchakliUchburchak();
        uchburchak.setGipotenuza(25);

        System.out.println(uchburchak.getGipotenuza());

        Person person = new Person();
        person.setFirstname("Karl");
        person.setLastname("Karlov");

        System.out.println(person.getFirstname() + " " + person.getLastname());


    }
}