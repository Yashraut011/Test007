// video 16 assignment setter and getter 32+33
package staticpackk;
import java.util.Scanner;
public class class33 {
	public static void main(String[] args) {
		
	
	
	Scanner sc=new Scanner(System.in);
	class32 aobj=new class32();
	
	System.out.println("Enter employe Name");
	aobj.setEmp_name(sc.nextLine());
	
	System.out.println("Enter employe id");
	aobj.setEmpid(sc.nextInt());
	
	System.out.println("Enter emp sal");
	aobj.setSalary(sc.nextDouble());
	
	System.out.println("Enter dept ");
	aobj.setEmpdept(sc.next());
	
	
	System.out.println("Name:"+aobj.getEmp_name());
	System.out.println("id:"+aobj.getEmpid());
	System.out.println("sal:"+aobj.getSalary());
	System.out.println("dept:"+aobj.getEmpdept());
//	Scanner sc=new Scanner(System.in);
//    System.out.println("enter empid");
//    String emp_id=sc.next();
//    class32 aobj=new class32();
//    aobj.setEmp_name(emp_id);
//    System.out.println("please enter student name");
//    aobj.setEmp_sal(emp_id);

  }
}
