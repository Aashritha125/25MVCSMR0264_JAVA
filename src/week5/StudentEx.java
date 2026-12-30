package week5;

class Student{
    int roll;
    String name;
    int phno;

    @Override
    public String toString() {
        return "Student{" +
                "roll=" + roll +
                ", name='" + name + '\'' +
                ", phno=" + phno +
                '}';
    }

    public Student(int roll, String name, int phno) {
        this.roll = roll;
        this.name = name;
        this.phno = phno;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhno() {
        return phno;
    }

    public void setPhno(int phno) {
        this.phno = phno;
    }
}

public class StudentEx {
    public static void main(String[] args) {
        Student obj=new Student(264,"aash",812599999 );
        System.out.println(obj);

    }
}
