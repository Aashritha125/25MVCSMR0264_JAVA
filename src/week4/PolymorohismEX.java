package week4;
//cpmpiletime polymorphism
class mat{
    int add(int a , int b){
        return a+b;
    }
    int add(int a , int b , int c){
        return a+b+c;
    }
}

public class PolymorohismEX {
    public static void main(String[] args) {
        mat obj=new mat();
        System.out.println(obj.add(10,20));//30
        System.out.println(obj.add(10,20,30));//60

    }
}
/*
polymorphism-2 types

Compiletime(method overloading)
runtime(method overriding)



Compiletime(method overloading)
----------------------
same class
method name should be same
return type should be same
no of paramerters should be differnt
---------------------------
runtime(method overriding)
-------------------------
multiple classes
method name should be same
return type should be same
no of paramerters should be same






 */