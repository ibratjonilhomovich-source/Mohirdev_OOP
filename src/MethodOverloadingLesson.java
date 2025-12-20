public class MethodOverloadingLesson {

    public void display(){
        System.out.println("method1");
    }

    public void display(int a){
        System.out.println("method2 " + a);
    }

    public void display(double a){
        System.out.println("method3 " + a);
    }

    public int add(int a, int b){
        return a+b;
    }

    public double add(double a, double b){
        return a+b;
    }

    public void sum(int a, int b){
        System.out.println("INT method");
    }

    public void sum(Long a, Long b){
        System.out.println("LONG method");
    }

    public static void main(String[] args) {

        MethodOverloadingLesson test = new MethodOverloadingLesson();
        test.display();
        test.display(1);
        test.display(2.0);

        test.sum(1, 2);
        test.sum(1L, 2L);
    }
}
