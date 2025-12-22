public class Xirurg extends Doctor{
    private String kasal_azo;

    public Xirurg(String name, String specialty, int age, String hospital, String kasal_azo) {
        super(name, specialty, age, hospital);
        this.kasal_azo = kasal_azo;
    }

    public void operatsiya(){
        System.out.println(specialty + " " + kasal_azo + " operatsiya qilmoqda!");
    }
}
