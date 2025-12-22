public class Doctor {
    String name;
    String specialty;
    int age;
    String hospital;

    public Doctor(String name, String specialty, int age, String hospital) {
        this.name = name;
        this.specialty = specialty;
        this.age = age;
        this.hospital = hospital;
    }

    public Doctor() {}

    public void holati(){
        System.out.println("Doctor bemorni ko'rikdan o'tkazmoqda");
    }
}
