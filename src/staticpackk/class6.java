//give two String a and b return the result to putting them together in the
//the order ab-ba,eg "hi" and "bye" return s "Hi bye hi";
// video 10
package staticpackk;

public class class6 {

	public String makeabba(String a,String b)
	{
		return a +" " +b +" " +a ;
		}
 public static void main(String[] args) {
	class6 aobj=new class6();
	String result=
	//String result =aobj.makeabba("hi","bye");
	aobj.makeabba("hi", "bye");
	System.out.println(result);
}
}
	