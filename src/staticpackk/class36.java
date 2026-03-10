// video 17 inheritance + this ,super() 36+37
package staticpackk;

public class class36 {
	
	void meth1()
	{
		System.out.println(10);
		System.out.println(this.meth2()+56);
	}
    int meth2()
    {
	 System.out.println(75);
	 System.out.println(96);
	 return this.meth3();
     }
    int meth3()
    {
   	System.out.println(74);
    		System.out.println(94);
    		return 74-92;
    		}
    	void meth4() {
    		System.out.println(56);
    	}
    	
    	class36()
    	{
    		this(52);
    		this.meth1();
    		System.out.println(85);
    	}
    	class36(int a)
    	{
    		System.out.println(a+7);
    }
}
