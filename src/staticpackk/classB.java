package staticpackk;     //video 8 from kishan sir java

public class classB {
	static int x=10;
	static int y=20;
	int z=80;
	
	static {
		System.out.println("test sb1 called ");
	    System.out.println("x==>"+x);
	    System.out.println("y==>"+y);
	}
	
   static void meth1()
   {
	  int x=100;
	   System.out.println("Static method called ");
       System.out.println("x==>"+x);
       System.out.println("y==>"+y);
   }
   public static void main(String[] args) {
	meth1();
	
}
   static 
   {
	   System.out.println("test sb2 called ");
       System.out.println(x);
       System.out.println(y);
   }
}
