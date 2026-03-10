// give a String return the String made of its first two 
//chars so the String "hello" yields "he " if the 
//String is shorter than length 2,return whatever there is so "x" 
//yealds "x" and the empty Sting "  " yields the empty String ""
// video 10 

package staticpackk;

public class class9 {

	public String FirstTwo(String str)
	{
		if ( str.length() <2)
			return  str;
		else 
			return str.substring(0,2);
	}
	public static void main(String[] args) {
		class9 aobj=new class9();
		String result =aobj.FirstTwo("java");
			System.out.println(result);
	}
	}

