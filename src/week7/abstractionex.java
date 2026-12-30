package week7;

abstract class zeenath{
    abstract void backshot();

}
class manu extends zeenath{

    @Override
    void backshot() {
        System.out.println("i know back shot");
    }
}

public class abstractionex {
    public static void main(String[] args) {
        zeenath obj=new manu();
        obj.backshot();

    }
}
/*
abstraction -2types

abstract class
interface

hiding implementation,showing only essential parts

note
if there is 1 abstract class or  1 interface
there should be atleast 1 class which implements its
 */