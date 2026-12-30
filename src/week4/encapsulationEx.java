package week4;
class Student1{
    int sid;
    String name;

    public String getName(String name) {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSid(int sid) {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0){
            this.sid = sid;

        }

    }





}
public class encapsulationEx{
    public static void main(String[] args) {

        Student1 obj=new Student1();
        obj.sid=101;
        obj.name="sai";

        System.out.println(obj.name);
        System.out.println(obj.sid);
    }
}
/*Binding data and methods together in an single entity(to protect data through method)
* keep variable pvt,
access variables through methods
*/
