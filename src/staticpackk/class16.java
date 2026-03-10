//Video 12
//give an array of int return true if 6 appers as either the first 
// or last elements in the array the array will be length 
// 1 or more firstlast{[1,2,6]} true ,{[6,1,2,3]} true{[13,6,2,3]}false
package staticpackk;

public class class16 {
	public boolean firstlast(int []nums )
	{
		if (nums [0]==6|| nums[nums.length-1]==6)
			
		{
			return true;
		}
		return false ;
	}
	  
	public static void main(String[]args)
	{
		class16 aobj=new class16();
		int input[]= {68,58,5,85};
		boolean result =aobj.firstlast(input );
		System.out.println(result);
	}

}
