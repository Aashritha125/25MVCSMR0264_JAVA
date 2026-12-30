package week4;

class Raj{
    int height=6;
    void height1(){
        System.out.println(height);
    }
    }




class Aash extends Raj {
    int height(){
        return 59;

    }

}

public class inheritanceEx {
    public static void main(String[] args) {


        Aash obj=new Aash();
        System.out.println(obj.height());
    obj.height1();
    }
}


/*
inheritance acquring properties & methods from one  class to others

toral 5

single
multi level
hirearchial level

java doent support multiple & hybrid

 */