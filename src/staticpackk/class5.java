//Give a string name eg:bob return a gretings  of the from "hello bob:
//String s1=new String ("hello bob");
//Sop(s1) String s2= new String ("hello alice");
//video 10

package staticpackk;

public class class5 {
	
public String HelloName(String name)
{
	return "Hello "+ name + "!";
}
public static void main(String[] args) {
	class5 aobj=new class5();
	String result=
	aobj.HelloName("Sujita");
	System.out.println(result);
} 
}
