import java.math.BigDecimal;

public class Car {

    private String rang;
    private String model;
    private BigDecimal narx;
    private Boolean avtomat;

    public Car(String rang, String model, BigDecimal narx, Boolean avtomat) {
        this.rang = rang;
        this.model = model;
        this.narx = narx;
        this.avtomat = avtomat;
    }

    public Car() {
    }

    public void infoCar(){
        System.out.println("Rangi - " + rang);
        System.out.println("Model - " + model);
        System.out.println("Narx - " + narx);
        System.out.println("Avtomat - " + avtomat);
    }
}
