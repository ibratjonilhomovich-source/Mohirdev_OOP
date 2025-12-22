public class Lor extends Doctor{
    private String kasal_azo;

    public Lor(String name, String specialty, int age, String hospital, String kasal_azo) {
        super(name, specialty, age, hospital);
        this.kasal_azo = kasal_azo;
    }

    public void korik(){
        System.out.println(specialty + " shifokor " + kasal_azo + " bo'yicha tekshiruv o'tkazmoqda!");
    }
}
