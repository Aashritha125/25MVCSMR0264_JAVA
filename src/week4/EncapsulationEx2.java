package week4;
class Employee{
    int Eid;
    String Ename;

    public int getEid() {
        return Eid;
    }

    public String getEname() {
        return Ename;
    }

    public void setEname(String ename) {
        Ename = ename;
    }

    public Employee(int eid, String ename) {
        this.Eid = eid;
        this.Ename = ename;
    }
}

public class EncapsulationEx2 {
    public static void main(String[] args) {
        Employee obj=new Employee(101,"hsaa");

        obj.setEname("aash");
        System.out.println(obj.getEname());


    }
}
