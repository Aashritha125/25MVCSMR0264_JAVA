package week4;
class Father{
    void smile1(){
        System.out.println("smile");

    }

}
class Brother extends Father{
    void smile2(){
        System.out.println("smile2");

    }

}
class Sister extends Father{
    void smile3(){
        System.out.println("smile3");

    }

}
public class HieraricalEx {
    public static void main(String[] args) {
         Brother obj=new Brother();
    obj.smile1();
    obj.smile2();


    }
}
