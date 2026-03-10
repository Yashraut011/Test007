// clone 22+23+24
package staticpackk;

public class class23 implements Cloneable{
	int x;     // instance variable
	int y;
	
	public class23 show() throws CloneNotSupportedException
	{
		class23 b=(class23)super.clone();
		return b ;
		
	}
	}

