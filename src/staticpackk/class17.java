// video 12
// give an array of ints, return true if the array is length 1 0r more
// and the first element and the last element are equal.
// {1,2,3},fasle ,{[1,2,3,1]} true,{[1,2,1]} true .
package staticpackk;

public class class17 {
	
	public boolean samefirstlast(int [] nums)
	{
		if(nums[0]==nums[nums.length-1])
		{
		  return true;
		}
		
		return false ;
		
	}
	public static void main(String[] args) {
		class17 ao=new class17();
		int input[]= {66,5,85,66};
		 boolean result=ao.samefirstlast(input);
				System.out.println(result);
	}
		
			
	}
	


