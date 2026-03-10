//video 12
// give an array of integer return the sum the first 2 
//elements in the array if the array length is less than 2 
// just sum  up the elements that exist return 0 if the array length
//is 0
package staticpackk;

public class class15 {
	int meth3(int[]arr)
	{
		if (arr.length>=2)
			return arr[0]+arr[1];
		else if (arr.length==1)
			return arr[0];
		else 
			return 0;
	}
	public static void main(String[] args) {
		{
			class15 aobj=new class15();
			int input []= {};
			int result=aobj.meth3(input);
			System.out.println(result);
	}
	}

}
