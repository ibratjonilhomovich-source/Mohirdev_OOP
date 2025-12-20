public class ConstructorLesson {

    int id;
    String name;

    public ConstructorLesson() {
        System.out.println("Constructor Lesson Constructor");
    }

    public ConstructorLesson(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void print() {
        System.out.println("id: " + id + "; name: " + name);
    }

}
