//give a String return a new String made of 3 copies last 2 
//chars of the origanal String the String length will be at least 2;
//video 10
package staticpackk;

public class class8 {
	public String Extraend(String str)
	{
		String s=str.substring(str.length()-2);
		return s + s + s ;
	}
 public static void main(String[] args) {
	 class8 ab=new class8();
	 String result=ab.Extraend("java");
	 System.out.println(result);
}
}
