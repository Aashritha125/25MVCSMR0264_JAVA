package week4;

class GrandMother {
    void beautiful(){
        System.out.println("beautiful");

    }


}

class Mother extends GrandMother {
    void beautiful2(){
        System.out.println("Beautiful");
    }
}

class Aashritha extends Mother {
    void beautiful1(){
        System.out.println(" more beautiful");
    }

}

public class familyEx {
    public static void main(String[] args) {
        Aashritha obj = new Aashritha();
        obj.beautiful();
        obj.beautiful1();
        obj.beautiful2();


    }
}
