package week5;

class Ammamma{

}
class Amma extends Ammamma{

}
class Son extends Amma{

}

public class instanceofexplample {
    public static void main(String[] args) {
        Son obj=new Son();
        System.out.println(obj instanceof Son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);


        Ammamma obj1=new Amma();
        System.out.println();

        System.out.println(obj1 instanceof Son);
        System.out.println(obj1 instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);
        System.out.println();


        Ammamma obj2=new Ammamma();

        System.out.println();

        System.out.println(obj1 instanceof Son);
        System.out.println(obj1 instanceof Ammamma);
        System.out.println(obj1 instanceof Amma);
        System.out.println();

        Ammamma obj3=new Son();
        System.out.println(obj3 instanceof Son);
        System.out.println(obj3 instanceof Ammamma);
        System.out.println(obj3 instanceof Amma);


    }
}

/*
instanceof  is an operator used to check whether
an object belongs to a particular class,
 subclass ,or implements a particular interface.

 insatnceof checks the actual object type, not just the refernce variable type

 */
