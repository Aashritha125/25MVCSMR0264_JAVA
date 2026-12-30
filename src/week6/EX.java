package week6;
class aashDad{
    void laddu(){
        System.out.println("aashdad won");
    }

}
class aash extends aashDad{
    void laddu(){
        System.out.println("aash won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}

public class EX {
    public static void main(String[] args) {
//        aashDad obj1 =new aashDad();
//        aash obj2=new aash();
        aashDad obj = new aash();
        obj.laddu();


    }
}
/*aashDad obj1 =new aashDad();
   reference       actual object
 */