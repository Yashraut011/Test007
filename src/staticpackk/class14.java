// video 11 kishan
//give an array of length return true if the array doesn't 
//contains 2 or 3  

package staticpackk;

public class class14 {
	boolean meth2(int []arr)
	{ 
		if (arr[0]!=2 &&arr[1]!=2 && arr[0]!=3 && arr[1]!=3)
			return true ;
		else 
			return false;
	}
	public static void main(String[] args) {
		class14 aobj=new class14();
		int input []= { 1,5,7};//157 t,125 f,{}t
		boolean result=aobj.meth2(input);
		System.out.println(result);
		
	}
	}

