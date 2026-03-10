// give a String return a String where for every char in the 
// original there are two chars.
// video 10.

package staticpackk;

public class class11 {
	public String doublechar(String str)
	{
		String s=" ";
		
		for(int i=0; i < str.length();i++)
		{
			s= s+str.charAt(i) + str.charAt(i);
		}
		return s;
	}
	public static void main(String[] args) {
	class11 aobj = new class11();
	String result = aobj.doublechar("java");
    System.out.println(result);    // jjaavvaa
    
	}

}
