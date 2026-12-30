package week4;
class Student{
    int aash;
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAash() {
        return aash;
    }

    public void setAash(int aash) {
        this.aash = aash;
    }
}


public class Encapsulation {
    static void main(String[] args) {

        Student obj=new Student();
        obj.aash=101;
        obj.name="sai";

        System.out.println(obj.name);
        System.out.println(obj.aash);
    }
}
/*Binding data and methods toget*/

