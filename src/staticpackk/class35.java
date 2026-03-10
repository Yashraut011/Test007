// video 17  inheritance 34+35

package staticpackk;

public class class35 extends class34{
 
	public static  void  meth2()
	{
		System.out.println("class35 method called ");
	}
	public  void main(String[] args) {
		new class35().meth2();
		new class34().meth1();
		
		
	   class34 aobj2=new class34();
	   class35 bobj1=new class35();
		
		//System.out.println(bobj1);
		//System.out.println(aobj2);
		//System.out.println(bobj1);
	}
}
