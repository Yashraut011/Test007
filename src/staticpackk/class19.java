// give 2 array of ints s, and b return true if they have the 
// same first element or they have same last element both arrays 
// will be length 1 or more ([1,2,3]),[7,3] true 123,732 fasle 

package staticpackk;

public class class19 {
	
	public boolean commonfind(int[]a, int []b)
	{
	if (a[0] ==b[0] || a[a.length-1]==b[b.length -1])
	{
	 return true ;
	}
	   return false;
	}
	public static void main(String[] args) {
		class19 aobj=new class19();
		int input1 []= {66,58,5,66};
		int input2 []= {6,5,5,66};
		boolean result =aobj.commonfind(input1,input2);
		System.out.println(result);
	}
}
