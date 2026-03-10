// give String even length , return the first half so the String
// "woo hoo" yields "woo" ;
// video 10.

package staticpackk;

public class class10 {
	public String Firsthalf(String str)
	{
		return str.substring(0,str.length()/2);
	}
	public static void main(String[] args) {
		class10 aobj=new class10();
		String result=aobj.Firsthalf("java");
	   System.out.println(result);
	}
	}


