// video 16 setter and getter 30+31
package staticpackk;
import java.util.Scanner;
public class class31 {
	
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
			System.out.println("enter student number");
			int rollno=sc.nextInt();
			class30 aobj=new class30();
			aobj.setStudentnumb(rollno);
			System.out.println("please enter student name");
			aobj.setStudentname(sc.next());
			System.out.println(aobj.getStudentname());
			System.out.println(aobj.getStudentnumb());
			sc.close();
}

}
