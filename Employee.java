import java.util.ArrayList;

class EmpDetail{

    int id;
    String name;
    String mob;
    double salary;

    EmpDetail(int id, String name, String mob, double salary){
        this.id=id;
        this.name=name;
        this.mob=mob;
        this.salary=salary;
    }
}
class Employee{
    public static void main(String[] args) {
        
        ArrayList<EmpDetail> emp =new ArrayList<>();

        emp.add(new EmpDetail(0011,"Kishor","48xxxxxx",94833.43));
        emp.add(new EmpDetail(0012,"Lalit","98xxxxxxx",98432.43));
        emp.add(new EmpDetail(0013,"kalyani","43xxxxxxx",45398.93));

        for (EmpDetail empd : emp) {
            System.out.println("ID : "+empd.id+"   Name : "+empd.name+"   Mob : "+empd.mob+"   Salary : "+empd.salary);
        }
    }
}