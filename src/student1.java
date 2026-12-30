public class student1{
    String name = "Aash";
    int roll = 264;

    void display() {
        System.out.println(name);
        System.out.println(roll);
    }

    public static void main(String[] args) {
        student1 s1 = new student1();
        s1.display();
    }
}