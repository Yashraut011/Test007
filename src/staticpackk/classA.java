package staticpackk; //video 8 kishan sir 

public class classA {

	static int x=m1();
	public static void main(String[] args) 
		{
			System.out.println(classA.x);
		}
		 static 
		{
			System.out.println(x);
			classA.x=x+20;
			
		}
		static int m1()
		{
			classA.x=50;
			return m2();
		}
		static int m2()
		{
			System.out.println(classA.x);
		    return 100;
		}
	}
