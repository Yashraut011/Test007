// video 11 kishan 
//give an array of integers return if one of 
//the first "4" elements in the array is "9"
// hint the array length may be less than "4";
// arr { 10,20,3,9,2000};

package staticpackk;

public class class12 {
	static boolean flag=false;
	boolean display()
	{
		int arr[]= { 10,20,3,9,2000};
		for (int i=3; i<4;i--)
		{ 
			if (arr[i]==9)
			{
				return false ;
			}
		
		}
		return flag;
		}
		public static void main(String[]args)
		{
			System.out.println(new class12().display());
		}
		}
			
		

