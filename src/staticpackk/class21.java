// video 13 
// object class 

package staticpackk;

public class class21 {
	
	void display()
	{
		System.out.println("hellooo");
	}

	public static void main(String[] args) {
		
		class21 aobj=new class21();
		class21 aobj2= new class21();
		 // aobj=null;
		//aobj.display();
	   System.out.println(aobj.hashCode());
		System.out.println(aobj2.hashCode());
		System.out.println(aobj.toString());
		System.out.println(aobj.getClass());
		//aobj.show();
		  System.gc();
		//ao.display();
	}
		protected void finalize()
		{
			System.out.println("garbage has been collected");
		
	}
}
