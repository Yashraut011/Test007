// video 11 kishan
// give an array length 3 if there is 2 in the array 
// followed by a 3 change the element 3to0 and return the changed array 
package staticpackk;

public class class13 {
	int []meth()
	{
		int arr[]= {1,2,3};
		for (int i=0; i<=arr.length-1;i++)
		{	
			if (arr[i]==2 && arr[i+1]==3)
				arr[i+1]=0;
			break;
	
	}
	  return arr;
}
    public static void main( String  []args)
    {
    	class13 aobj= new class13();
    	int result []=aobj.meth();
    	System.out.println("result :");
    	  for (int x : result)
    	{
    		System.out.println(x+" ");
    	}

}
    }