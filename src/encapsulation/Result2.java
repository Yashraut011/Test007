package encapsulation;

public class Result2 {
public static void main(String []args ) {

Test2 t1=new Test2();
Test2 t2=new Test2();

t1.setId(11);
t1.setEmpname("yash");
t1.setSalary(10000d);

t2.setId(13);
t2.setEmpname("sweety");
t2.setSalary(200000d);

System.out.println(t1.getId());
System.out.println(t1.getEmpname());
System.out.println(t1.getSalary());
System.out.println();

System.out.println(t2.getId());
System.out.println(t2.getEmpname());
System.out.println(t2.getSalary());


}
}